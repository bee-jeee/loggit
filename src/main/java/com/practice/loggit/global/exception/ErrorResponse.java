package com.practice.loggit.global.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.util.List;

@Getter
public class ErrorResponse {

    private final int status;
    private final String message;
    private final List<ValidationError> errors;

    private ErrorResponse(int status, String message, List<ValidationError> errors) {
        this.status = status;
        this.message = message;
        this.errors = errors;
    }

    // BusinessException용: errors는 빈 리스트
    public static ErrorResponse of(ErrorCode errorCode) {
        return new ErrorResponse(
                errorCode.getStatus().value(),
                errorCode.getMessage(),
                List.of());
    }

    // 검증 실패용: 400 고정
    public static ErrorResponse ofValidation(List<ValidationError> errors) {
        return new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "입력값이 올바르지 않습니다.",
                errors);
    }

    // 필드 하나의 오류 (field, message 쌍)
    @Getter
    public static class ValidationError {
        private final String field;
        private final String message;

        public ValidationError(String field, String message) {
            this.field = field;
            this.message = message;
        }
    }
}