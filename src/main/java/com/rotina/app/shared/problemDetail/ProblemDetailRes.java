package com.rotina.app.shared.problemDetail;

import com.rotina.app.shared.Enum.EnumErrorCode;
import com.rotina.app.shared.GlobalError.ApiException;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class ProblemDetailRes {

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ProblemDetail> handleException(ApiException ex) {

        EnumErrorCode errorCode = ex.getErrorCode();

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(errorCode.getStatus(), errorCode.getMessage());
        problemDetail.setTitle(errorCode.getTitle());

        return ResponseEntity.status(errorCode.getStatus()).body(problemDetail);
    }
}
