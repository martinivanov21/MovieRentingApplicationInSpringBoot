package be.kdg.programming3.projectspring.exceptions;

import org.springframework.dao.DataAccessException;

import java.sql.SQLException;

public class DataBaseException extends RuntimeException {

    public DataBaseException(String message, SQLException cause) {
        super(message, cause);
    }
    public DataBaseException(String message, DataAccessException cause) {
        super(message, cause);
    }
    public DataBaseException(String message) {
        super(message);
    }

}
