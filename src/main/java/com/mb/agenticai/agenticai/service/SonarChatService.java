package com.mb.agenticai.agenticai.service;

import com.mb.agenticai.agenticai.dto.PatientDataRequest;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.stereotype.Service;


@Service
public class SonarChatService {

    private final OpenAiChatModel chatModel;

    public SonarChatService(OpenAiChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public String chat(String prompt) {
        return chatModel.call(prompt);
    }

    public String generateClinicalSummary(PatientDataRequest data) {
    StringBuilder prompt = new StringBuilder();
    prompt.append("Summarize the following patient's clinical information for a clinician.\n");
    if (data.getVitals() != null) {
        prompt.append("Vitals: ").append(data.getVitals().toString()).append("\n");
    }
    if (data.getMedications() != null) {
        prompt.append("Medications: ").append(String.join(", ", data.getMedications())).append("\n");
    }
    if (data.getLabs() != null) {
        prompt.append("Lab Results: ").append(data.getLabs().toString()).append("\n");
    }
    if (data.getConditions() != null) {
        prompt.append("Conditions: ").append(String.join(", ", data.getConditions())).append("\n");
    }
    prompt.append("Generate a brief, clinically relevant summary in natural language.");
    return chat(prompt.toString());
}

}
