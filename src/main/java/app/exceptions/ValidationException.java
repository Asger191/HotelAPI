package app.exceptions;

import java.lang.Exception;

/**
 * Purpose: To handle validation exceptions in the API
 * Author: Thomas Hartmann
 */
public class ValidationException extends Exception {
    public ValidationException(String message) {
        super(message);
    }
}
