package com.playwrite.test.util;


import com.playwrite.test.enums.FailureType;
import com.playwrite.test.service.AIHealingService;

public class HealingManager {

    private final FailureAnalyzer analyzer;
    private final RetryHandler retryHandler;
    private final AIHealingService aiService;

    public HealingManager(
            FailureAnalyzer analyzer,
            RetryHandler retryHandler,
            AIHealingService aiService) {

        this.analyzer = analyzer;
        this.retryHandler = retryHandler;
        this.aiService = aiService;
    }

    public void handleFailure(
            int statusCode,
            String expectedSchema,
            String actualResponse,
            String error) {

        FailureType type =
                analyzer.analyze(statusCode, error);

        switch (type) {
            case AUTHENTICATION:
                System.out.println(
                        "Trigger token refresh");

                break;
            case RATE_LIMIT:
            case TRANSIENT_SERVER:
                System.out.println(
                        "Consider controlled retry");

                break;
            case SCHEMA_MISMATCH:

                String diagnosis =
                        aiService.analyzeFailure(
                                expectedSchema,
                                actualResponse,
                                error
                        );

                System.out.println(diagnosis);
                break;
            default:
                System.out.println(
                        "Manual investigation required");
        }
    }
}
