package team2.oap2000.utils;

import org.mindrot.jbcrypt.BCrypt;

/**
 * The PasswordHasher class provides methods for hashing passwords and verifying
 * passwords against hashed values. It uses the BCrypt password hashing
 * algorithm, which is a secure way to store and verify passwords.
 * <p>
 * This class is typically used in scenarios involving user authentication where
 * passwords should not be stored in plain text for security reasons.
 * <p>
 * Usage:
 * 
 * <pre>
 * PasswordHasher hasher = new PasswordHasher();
 * String hashedPassword = hasher.hash("myPassword123");
 * boolean isMatch = hasher.checkPassword("myPassword123", hashedPassword);
 * </pre>
 * 
 * @since 1.0
 * @author Sindre Simarud Novi
 */
public class PasswordHasher {

    /**
     * Hashes a plain text password using BCrypt.
     *
     * @param plainPassword The plain text password to be hashed.
     * @return The hashed password.
     */
    public String hash(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt());
    }

    /**
     * Checks a plain text password against a hashed password to determine if they
     * match.
     *
     * @param plainPassword  The plain text password.
     * @param hashedPassword The hashed password for comparison.
     * @return True if the passwords match, false otherwise.
     */
    public boolean checkPassword(String plainPassword, String hashedPassword) {
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }
}
