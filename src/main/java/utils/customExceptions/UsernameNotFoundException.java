package team2.oap2000.utils.customExceptions;

/**
 * The UsernameNotFoundException is a custom exception used to indicate
 * that a username could not be found in the system.
 * <p>
 * It is typically thrown when a search or retrieval operation is performed
 * for a username that does not exist in the database or data source.
 * <p>
 * Usage:
 * 
 * <pre>
 * throw new UsernameNotFoundException("Username not found in the database.");
 * </pre>
 * 
 * @since 1.0
 * @author Sindre Simarud Novi
 */
public class UsernameNotFoundException extends Exception {

    /**
     * Constructs a new UsernameNotFoundException with the specified detail message.
     *
     * @param message The detail message (which is saved for later retrieval by the
     *                {@link Throwable#getMessage()} method)
     */
    public UsernameNotFoundException(String message) {
        super(message);
    }
}
