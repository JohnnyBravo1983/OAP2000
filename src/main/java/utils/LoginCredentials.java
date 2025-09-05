package team2.oap2000.utils;

/**
 * The LoginCredentials class represents the login information for a user,
 * encapsulating the username and password.
 * <p>
 * This class is typically used to transport user credentials within the
 * application, especially in contexts involving user authentication and
 * validation.
 * <p>
 * Usage:
 * 
 * <pre>
 * LoginCredentials credentials = new LoginCredentials("user123", "password321");
 * String username = credentials.getUsername();
 * String password = credentials.getPassword();
 * </pre>
 * 
 * @since 1.0
 * @author Sindre Simarud Novi
 */
public class LoginCredentials {
    private String username;
    private String password;

    /**
     * Constructs a new LoginCredentials instance with a specified username and
     * password.
     *
     * @param username The username of the user.
     * @param password The password of the user.
     */
    public LoginCredentials(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /**
     * Retrieves the username of this login credential.
     *
     * @return The username.
     */
    public String getUsername() {
        return username;
    }

    /**
     * Retrieves the password of this login credential.
     *
     * @return The password.
     */
    public String getPassword() {
        return password;
    }
}
