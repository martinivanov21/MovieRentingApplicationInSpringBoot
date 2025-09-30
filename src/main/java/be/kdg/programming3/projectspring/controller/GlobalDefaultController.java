package be.kdg.programming3.projectspring.controller;

import be.kdg.programming3.projectspring.exceptions.MovieAlreadyRentedByCustomer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalDefaultController {
    private Logger logger = LoggerFactory.getLogger(GlobalDefaultController.class);

    //the controller for the errors from the database
    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(DataAccessException.class)
    public String handleDataBaseException(DataAccessException e){
        logger.error("There is a problem with loading the DataBase!");
        return e.getMessage();
    }

    // the controller for the error when movie is already rented by the person
    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(MovieAlreadyRentedByCustomer.class)
    public ResponseEntity<Map<String,String>> handleMovieAlreadyRentedException(MovieAlreadyRentedByCustomer ex) {
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", "Conflict");
        errorResponse.put("message", ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);

    }
}
