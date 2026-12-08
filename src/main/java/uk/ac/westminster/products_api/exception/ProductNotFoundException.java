package uk.ac.westminster.products_api.exception;

// Unchecked: no caller is forced to catch it. GlobalExceptionHandler turns it into a 404.
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("Product with id " + id + " was not found");
    }
}
