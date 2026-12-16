package com.playwrite.test.util;


import com.microsoft.playwright.APIResponse;

import java.util.function.Supplier;

public class RetryHandler {

    private static final int MAX_RETRIES = 3;

    public APIResponse executeWithRetry(
            Supplier<APIResponse> request) {

        APIResponse response = null;

        for (int attempt = 0;
             attempt <= MAX_RETRIES;
             attempt++) {

            response = request.get();

            int status = response.status();

            if (status != 429 &&
                    status != 502 &&
                    status != 503 &&
                    status != 504) {
                return response;
            }

            if (attempt == MAX_RETRIES) {
                return response;
            }

            long delay = 1000L * (1L << attempt);

            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
        }
        return response;
    }
}
