package com.findthatcream.exceptionfileio;

/**
 * Thrown when invalid data is provided for an ice cream product.
 * This is an unchecked exception — extends RuntimeException.
 *
 * <p>HOW THIS FITS INTO FINDTHATCREAM: Thrown when admin tries to add
 * a product with a blank brand, blank flavor name, or invalid id.</p>
 *
 * <p>SPRING BOOT CONNECTION: In Project 22, this becomes a 400 Bad Request
 * response handled by @ControllerAdvice.</p>
 *
 * @author Nabeel Mirza
 * @version 1.0.0
 */
public class InvalidProductException extends RuntimeException {

    public InvalidProductException(String message) {
        super(message);
    }
}