package stats;

/**
 * Exception thrown when the input is invalid for standard deviation calculation.
 */
public class InvalidInputException extends Exception {
    /**
     * Creates a new invalid input exception.
     *
     * @param message explanation of the error
     */
    public InvalidInputException(String message) {
        super(message);
    }
}
