package com.fideljose.SpringMiscellaneousExamples.errors;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class ErrorHandler {

    //private static final Logger LOG = LoggerFactory.getLogger(ErrorHandler.class.getName());

    @ExceptionHandler(value = {CustomeException.class})
    public ResponseEntity<ErrorEstructure> customeException(CustomeException customeException){
        log.error(customeException.getMessage(), customeException);
        return new ResponseEntity<>(customeException.getErrorEstructure(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(value = {Exception.class, RuntimeException.class})
    public ResponseEntity<ErrorEstructure> customeExceptiongLOBAL(Throwable throwable){
        log.error(throwable.getMessage(), throwable);
        return new ResponseEntity<>(new ErrorEstructure(
                "Request body incorrect!", "error", "517"),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
