package com.re.session8.model.custom_exception;

import com.re.session8.model.dto.response.ApiDataResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({
            MarketClosedException.class,
            InsufficientFundsException.class,
            MarginViolationException.class
    })
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String,Object> handleBusiness(
            Exception ex
    ) {

        Map<String,Object> response
                = new HashMap<>();

        response.put("status",400);

        response.put(
                "error",
                "Bad Request"
        );

        response.put(
                "message",
                ex.getMessage()
        );

        response.put(
                "timestamp",
                LocalDateTime.now()
        );

        return response;
    }

    @ExceptionHandler(
            MethodArgumentNotValidException.class
    )
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiDataResponse<Object> handleValidation(
            MethodArgumentNotValidException ex
    ) {

        String message =
                ex.getBindingResult()
                        .getAllErrors()
                        .get(0)
                        .getDefaultMessage();

        return new ApiDataResponse<>(
                false,
                message,
                null,
                "Bad Request",
                HttpStatus.BAD_REQUEST
        );
    }
}