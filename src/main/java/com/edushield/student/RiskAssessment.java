package com.edushield.student;

import java.util.List;

public record RiskAssessment(int score, RiskLevel level, List<String> indicators, String recommendation) {
}
