package com.playwrite.test.enums;

public enum FailureType {
    AUTHENTICATION,
    RATE_LIMIT,
    TRANSIENT_SERVER,
    SERVER_ERROR,
    REQUEST_VALIDATION,
    SCHEMA_MISMATCH,
    UNKNOWN
}