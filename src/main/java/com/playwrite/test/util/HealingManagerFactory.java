package com.playwrite.test.util;

import com.playwrite.test.service.AIHealingService;

public class HealingManagerFactory {

    private static final HealingManager INSTANCE =
            createInstance();

    private static HealingManager createInstance() {

        FailureAnalyzer analyzer =
                new FailureAnalyzer();

        RetryHandler retryHandler =
                new RetryHandler();

        AIHealingService aiService =
                new AIHealingService();

        return new HealingManager(
                analyzer,
                retryHandler,
                aiService
        );
    }

    public static HealingManager getInstance() {
        return INSTANCE;
    }
}
