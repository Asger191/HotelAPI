package app.exceptions;

import java.lang.Exception;

/**
 * Purpose of this class is to
 * Author: Thomas Hartmann
 */
public class EntityNotFoundException extends Exception {

    public EntityNotFoundException(String message) {
        super(message);
    }
}
