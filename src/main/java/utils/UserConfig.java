package team2.oap2000.utils;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * The UserConfig class represents a user configuration, including the username
 * and a hashed password. It provides functionality to create UserConfig
 * instances from JSON data and to load multiple UserConfig instances from a
 * JSON array.
 * <p>
 * This class is used within the context of user authentication and data
 * management, allowing the application to store and retrieve user credentials
 * in a
 * structured format.
 * <p>
 * 
 * @since 1.0
 * @author Sindre Simarud Novi
 */
public class UserConfig {

    private String username;
    private String passwordHash;

    /**
     * Constructs a new UserConfig instance with the specified username and password
     * hash.
     *
     * @param username     The username of the user.
     * @param passwordHash The hashed password of the user.
     */
    public UserConfig(String username, String passwordHash) {
        this.username = username;
        this.passwordHash = passwordHash;
    }

    /**
     * Gets the username of this user configuration.
     *
     * @return The username.
     */
    public String getUsername() {
        return username;
    }

    /**
     * Gets the password hash of this user configuration.
     *
     * @return The password hash.
     */
    public String getPasswordHash() {
        return passwordHash;
    }

    /**
     * Creates a UserConfig instance from a JSONObject. The method retrieves the
     * username and password hash directly from the JSONObject.
     *
     * @param userObject The JSONObject containing user data.
     * @return A new UserConfig instance with the extracted username and password
     *         hash.
     */
    public static UserConfig fromJson(JSONObject userObject) {
        String username = userObject.getString("username");
        String passwordHash = userObject.getString("password");

        return new UserConfig(username, passwordHash);
    }

    /**
     * Loads all user configurations from a JSON array string. This method parses
     * the JSON string into an array of JSONObject, converts each to a UserConfig
     * instance, and returns an array of these instances.
     *
     * @param jsonContent A string representing a JSON array of user configurations.
     * @return An array of UserConfig instances.
     */
    public static UserConfig[] loadAll(String jsonContent) {
        JSONArray usersArray = new JSONArray(jsonContent);
        UserConfig[] configs = new UserConfig[usersArray.length()];

        for (int i = 0; i < usersArray.length(); i++) {
            configs[i] = fromJson(usersArray.getJSONObject(i));
        }

        return configs;
    }
}
