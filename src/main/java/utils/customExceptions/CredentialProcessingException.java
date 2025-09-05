package team2.oap2000.utils.customExceptions;

/**
 * The CredentialProcessingException is a custom exception that indicates
 * an error occurred during the processing of user credentials.
 * <p>
 * This exception is typically thrown when there are issues in operations such
 * as
 * reading, parsing, or saving user credentials, and it can wrap lower-level
 * exceptions
 * (like IOExceptions or JSON parsing exceptions) that provide more details
 * about the root cause.
 * <p>
 * Usage:
 * 
 * <pre>
 * throw new CredentialProcessingException("Error processing credentials", e);
 * </pre>
 * 
 * where 'e' is the underlying exception that caused this error.
 * 
 * @since 1.0
 * @author Sindre Simarud Novi
 */
public class CredentialProcessingException extends Exception {

    /**
     * Constructs a new CredentialProcessingException with a detailed message and
     * the root cause.
     *
     * @param message The detail message explaining the reason for the exception.
     * @param cause   The cause (which is saved for later retrieval by the
     *                {@link Throwable#getCause()} method).
     */
    public CredentialProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}