package com.aninga.aninga_backend.common.exceptions;

public class DuplicatedTrackingEntryException extends RuntimeException {
    public DuplicatedTrackingEntryException(String message) {
        super(message);
    }
}
