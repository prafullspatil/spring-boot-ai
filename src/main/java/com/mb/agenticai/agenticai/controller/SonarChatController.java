package com.mb.agenticai.agenticai.controller;

import com.mb.agenticai.agenticai.dto.ChatRequest;
import com.mb.agenticai.agenticai.dto.PatientDataRequest;
import com.mb.agenticai.agenticai.service.SonarChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/ai")
public class SonarChatController {

    private final SonarChatService sonarChatService;

    public SonarChatController(SonarChatService sonarChatService) {
        this.sonarChatService = sonarChatService;
    }

    @PostMapping("/ask")
    public String ask(@RequestBody ChatRequest request) {
        if (request.getUserPrompt() == null || request.getUserPrompt().trim().isEmpty()) {
            throw new IllegalArgumentException("Prompt must not be null or empty");
        }
        return sonarChatService.chat(request.getUserPrompt());
    }

    @PostMapping("/summarize")
public String summarize(@RequestBody PatientDataRequest request) {
    return sonarChatService.generateClinicalSummary(request);
}


     @GetMapping("/ask")
    public String ask(@RequestParam String prompt) {
        return sonarChatService.chat(prompt);
    }
}
