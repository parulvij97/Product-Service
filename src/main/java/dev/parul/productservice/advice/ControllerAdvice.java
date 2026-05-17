package dev.parul.productservice.advice;


import dev.parul.productservice.dtos.ErrorDTO;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

@org.springframework.web.bind.annotation.ControllerAdvice
public class ControllerAdvice {

    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<ErrorDTO> handleException(){
        ErrorDTO error=new ErrorDTO();
        error.setMessage("Something went wrong . Please try again");
        ResponseEntity<ErrorDTO> responseEntity=new ResponseEntity<>(error, HttpStatusCode.valueOf(404));
        return responseEntity;
    }

}
