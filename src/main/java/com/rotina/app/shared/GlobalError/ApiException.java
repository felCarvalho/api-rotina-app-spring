package com.rotina.app.shared.GlobalError;

import com.rotina.app.shared.Enum.EnumErrorCode;

public class ApiException extends RuntimeException {

    private final EnumErrorCode errorCode;

    ApiException(EnumErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

    ApiException(EnumErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public EnumErrorCode getErrorCode() {
        return errorCode;
    }
}
