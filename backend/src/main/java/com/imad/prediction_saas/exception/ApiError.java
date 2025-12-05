package com.imad.prediction_saas.exception;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class ApiError {
    private int status;
    private String error;
    private String message;
    private String path;
    private String traceId;
    private List<FieldValidationError> fieldErrors;

    @Getter
    @Setter
    public static class FieldValidationError {
        private String field;
        private String message;

        public FieldValidationError() {}

        public FieldValidationError(String field, String message) {
            this.field = field;
            this.message = message;
        }
    }
}
