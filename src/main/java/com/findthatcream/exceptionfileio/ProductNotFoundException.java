package com.findthatcream.exceptionfileio;

/**
 * Thrown when a requested ice cream product cannot be found in the catalog.
 * This is a checked exception — callers must handle or declare it.
 *
 * <p>HOW THIS FITS INTO FINDTHATCREAM: Thrown when a user searches for a
 * flavor or brand that does not exist in the catalog.</p>
 *
 * <p>SPRING BOOT CONNECTION: In Project 22, this becomes a global exception
 * handled by @ControllerAdvice, returning a 404 HTTP response to the client.</p>
 *
 * @author Nabeel Mirza
 * @version 1.0.0
 */
public class ProductNotFoundException extends Exception {

    public ProductNotFoundException(String message) {
        super(message);
    }
}