package com.playwrite.test.util;


import com.playwrite.test.enums.FailureType;

public class FailureAnalyzer {

    public FailureType analyze(
            int statusCode,
            String errorMessage) {

        if (statusCode == 401) {
            return FailureType.AUTHENTICATION;
        }

        if (statusCode == 429) {
            return FailureType.RATE_LIMIT;
        }

        if (statusCode == 502 ||
                statusCode == 503 ||
                statusCode == 504) {
            return FailureType.TRANSIENT_SERVER;
        }

        if (statusCode >= 500) {
            return FailureType.SERVER_ERROR;
        }

        if (statusCode == 400 ||
                statusCode == 422) {
            return FailureType.REQUEST_VALIDATION;
        }

        if (errorMessage != null &&
                errorMessage.contains("schema")) {
            return FailureType.SCHEMA_MISMATCH;
        }

        return FailureType.UNKNOWN;
    }
}
