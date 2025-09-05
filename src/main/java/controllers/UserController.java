package team2.oap2000.controllers;

import javax.swing.JOptionPane;
import team2.oap2000.utils.ConfigLoader;
import team2.oap2000.utils.PasswordHasher;
import team2.oap2000.utils.customExceptions.UsernameNotFoundException;

/**
 * The UserController class is responsible for handling user-related operations
 * such as authentication and account creation. It interacts with ConfigLoader
 * to manage user credentials and uses PasswordHasher for password security.
 * <p>
 * This class is a central part of the application's user management system,
 * ensuring secure and reliable user authentication and registration.
 * 
 * @since 1.0
 * @author Sindre Simarud Novi
 */
public class UserController {

    private String configFilePath = "src/main/resources/config.json";
    private ConfigLoader configLoader = new ConfigLoader(configFilePath);
    private PasswordHasher passwordHasher = new PasswordHasher();

    /**
     * Authenticates a user based on a username and password.
     * <p>
     * It checks the provided credentials against the stored user information.
     * The password is verified using PasswordHasher.
     *
     * @param username The username of the user trying to log in.
     * @param password The password of the user trying to log in.
     * @return True if authentication is successful, false otherwise.
     */
    public boolean authenticate(String username, char[] password) {
        if (username == null || username.isEmpty() || password.length == 0) {
            JOptionPane.showMessageDialog(null, "You must input a valid username and password",
                    "Username or Password Input Fault", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        try {
            String storedPassword = configLoader.loadCredentials(username).getPassword();
            if (passwordHasher.checkPassword(new String(password), storedPassword)) {
                return true; // Correct username and password
            } else {
                JOptionPane.showMessageDialog(null, "Invalid password", "Login Error", JOptionPane.ERROR_MESSAGE);
                return false; // Correct username but wrong password
            }
        } catch (Exception e) {
            if (e.getMessage().contains("Username not found")) {
                JOptionPane.showMessageDialog(null, "Username does not exist", "Login Error",
                        JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "An error occurred during authentication", "Authentication Error",
                        JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
            return false;
        }
    }

    /**
     * Creates a new user account with the given username and password.
     * <p>
     * The method ensures the username is unique and the password meets
     * certain complexity requirements. The password is hashed before storage.
     *
     * @param username The desired username for the new account.
     * @param password The desired password for the new account.
     * @return True if the account is created successfully, false otherwise.
     * @throws UsernameNotFoundException if the username already exists.
     */
    public boolean createAccount(String username, char[] password) throws UsernameNotFoundException {
        // Check if username is empty
        if (username == null || username.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Username cannot be empty.",
                    "Username Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Check if password meets complexity requirements
        if (!isPasswordComplex(password)) {
            JOptionPane.showMessageDialog(null,
                    "The password must be at least eight characters long and include at least one digit, one upper case letter, one lower case letter, and one special character.",
                    "Password Complexity Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        try {
            return configLoader.createAccount(username, password);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "An unexpected error occurred", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Checks if the provided password meets the specified complexity requirements.
     * <p>
     * The password must be at least eight characters long and include at least one
     * digit,
     * one upper case letter, one lower case letter, and one special character.
     *
     * @param password The password to be checked.
     * @return True if the password meets the complexity requirements, false
     *         otherwise.
     */
    private boolean isPasswordComplex(char[] password) {
        String passwordStr = new String(password);
        return passwordStr.matches("(?=.*[0-9])" + // At least one digit
                "(?=.*[a-z])" + // At least one lower case letter
                "(?=.*[A-Z])" + // At least one upper case letter
                "(?=.*[!*@#$%^&+=])" + // At least one special character
                "(?=\\S+$).{8,}"); // At least 8 characters
    }
}
