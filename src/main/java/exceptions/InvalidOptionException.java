package exceptions;

/**
 * An exception used to report invalid menu option selection.
 *
 * Custom checked exception thrown when an invalid menu choice is submitted.
 *
 * @author Ranish Raj Kayastha
 */
public class InvalidOptionException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a new InvalidOptionException with null message.
     */
    public InvalidOptionException() {
        super();
    }

    /**
     * Constructs a new InvalidOptionException with a descriptive error message.
     *
     * @param message description of why the option was invalid.
     */
    public InvalidOptionException(String message) {
        super(message);
    }

    /**
     * Constructs a new InvalidOptionException with a message and causing exception.
     *
     * @param message description of the error.
     * @param cause underlying cause.
     */
    public InvalidOptionException(String message, Throwable cause) {
        super(message, cause);
    }
}