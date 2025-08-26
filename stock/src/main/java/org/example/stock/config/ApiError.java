package org.example.stock.config;

import java.time.OffsetDateTime;
import java.util.List;

public record ApiError(
        OffsetDateTime timestamp,
        int status,
        ErrorCodes code,
        String message,
        List<FieldError> details
) {
    public record FieldError(String field, String message) {}
}
