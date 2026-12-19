package com.payflow.payflow.web;


import com.payflow.payflow.model.InvalidStatusChangeException;
import com.payflow.payflow.model.PaymentNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tools.jackson.databind.exc.MismatchedInputException;

import java.util.Arrays;

@RestControllerAdvice
public class ErrorHandler {

    public record ErrorResponse(String error){};

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleValidation(MethodArgumentNotValidException e){
        String errorMessage = e.getBindingResult().getFieldErrors().stream().map(error->error.getDefaultMessage()).findFirst().orElse("Invalid Message");
        return new  ErrorResponse(errorMessage);
    }


    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleUnreadable( HttpMessageNotReadableException e){

        Throwable cause =e;

        while(cause != null){
            if(cause instanceof MismatchedInputException mie && mie.getTargetType()!=null){
                Class<?> target = mie.getTargetType();

                if(target.isEnum()){
                    return new ErrorResponse("Unknown status. Allowed values: "+ Arrays.toString(target.getEnumConstants()));
                }

                if(target == Long.class || target == long.class){
                    return new ErrorResponse("amountInPaise must be a whole number of paise, e.g. 19950 for ₹199.50");
                }
            }
            cause =cause.getCause();
        }
        return new ErrorResponse("Invalid request body. please send valid JSON");
    }

    @ExceptionHandler(InvalidStatusChangeException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleInvalidMove(InvalidStatusChangeException e){
        return  new ErrorResponse(e.getMessage());
    }


    @ExceptionHandler(PaymentNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleNotFound(PaymentNotFoundException e)
    {
        return new ErrorResponse(e.getMessage());
    }

}
