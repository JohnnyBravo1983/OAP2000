package team2.oap2000.utils;

import team2.oap2000.utils.customExceptions.CredentialProcessingException;
import team2.oap2000.utils.customExceptions.UsernameNotFoundException;

import org.json.JSONObject;
import org.json.JSONArray;
import org.json.JSONException;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import javax.swing.JOptionPane;

/**
 * The ConfigLoader class handles loading and managing user credentials from a
 * configuration file.
 * It offers functionality to load specific user credentials and to create new
 * user accounts, storing them
 * in the configuration file.
 * <p>
 * This class is integral to the user authentication process, enabling user
 * login and account creation
 * within the application.
 * <p>
 * 
 * @since 1.0
 * @author Sindre Simarud Novi
 */
public class ConfigLoader {

    private String configFilePath;

    /**
     * Constructs a ConfigLoader with a specified path to the configuration file.
     *
     * @param configFilePath The file path of the configuration file.
     */
    public ConfigLoader(String configFilePath) {
        this.configFilePath = configFilePath;
    }

    /**
     * Loads the credentials of a specific user based on the provided username.
     * This method searches through the configuration file for a matching username
     * and returns its credentials.
     *
     * @param inputUsername The username to search for.
     * @return LoginCredentials object if the username is found.
     * @throws UsernameNotFoundException     if the username is not found in the
     *                                       configuration file.
     * @throws CredentialProcessingException for errors related to file reading or
     *                                       JSON processing.
     */
    public LoginCredentials loadCredentials(String inputUsername) throws Exception {
        try {
            String data = new String(Files.readAllBytes(Paths.get(configFilePath)));
            JSONArray jsonArray = new JSONArray(data);

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject userObject = jsonArray.getJSONObject(i);
                String storedUsername = userObject.getString("username");

                if (storedUsername.equals(inputUsername)) {
                    String storedHashedPassword = userObject.getString("password");
                    return new LoginCredentials(storedUsername, storedHashedPassword);
                }
            }
            throw new UsernameNotFoundException("Username not found.");

        } catch (IOException e) {
            throw new CredentialProcessingException("Error reading from the config file.", e);
        } catch (JSONException e) {
            throw new CredentialProcessingException("Error processing the credentials.", e);
        }
    }

    /**
     * Checks if a given username already exists in the configuration file.
     *
     * @param username The username to check.
     * @return True if the username exists, false otherwise.
     * @throws IOException If there is an error reading from the configuration file.
     */
    private boolean usernameExists(String username) throws IOException {
        JSONArray usersArray = loadUsers();
        for (int i = 0; i < usersArray.length(); i++) {
            JSONObject userObj = usersArray.getJSONObject(i);
            if (userObj.getString("username").equals(username)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Loads the array of users from the configuration file.
     *
     * @return A JSONArray containing user data.
     * @throws IOException If there is an error reading from the configuration file.
     */
    private JSONArray loadUsers() throws IOException {
        File configFile = new File(configFilePath);
        if (!configFile.exists() || configFile.length() == 0) {
            return new JSONArray(); // Empty JSON array if file doesn't exist or is empty
        }
        String content = new String(Files.readAllBytes(Paths.get(configFilePath)));
        return new JSONArray(content);
    }

    private PasswordHasher passwordHasher = new PasswordHasher();

    /**
     * Creates a new user account with the provided username and password.
     * The method checks for the existence of the username, hashes the password, and
     * stores the new user
     * in the configuration file.
     *
     * @param username The username for the new account.
     * @param password The password for the new account.
     * @return True if the account is created successfully, false otherwise.
     */
    public boolean createAccount(String username, char[] password) {
        try {
            String hashedPassword = passwordHasher.hash(new String(password)); // Hash password

            // Check if username already exists
            if (usernameExists(username)) {
                System.out.println("Username already exists.");
                JOptionPane.showMessageDialog(null, "Username already exists.", "Username already exists.",
                        JOptionPane.ERROR_MESSAGE);
                return false;
            }

            // Create user JSON object
            JSONObject userObj = new JSONObject();
            userObj.put("username", username);
            userObj.put("password", hashedPassword); // Store hashed password

            // Add new user to the array and write to the file
            JSONArray usersArray = loadUsers();
            usersArray.put(userObj);

            Files.write(Paths.get(configFilePath), usersArray.toString().getBytes(),
                    StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);

            return true; // Account created successfully
        } catch (Exception e) {
            e.printStackTrace();
            return false; // Account creation failed
        }
    }
}
