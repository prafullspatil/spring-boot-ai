package com.mb.agenticai.agenticai.dto;

import java.util.List;
import java.util.Map;

import lombok.Data;

@Data
public class PatientDataRequest {
    private Map<String, Object> vitals;
    private List<String> medications;
    private Map<String, Object> labs;
    private List<String> conditions;

    // Getters and setters for each field

}
