package team2.oap2000.views;

import team2.oap2000.controllers.UserController;

import javax.swing.*;
import java.awt.*;
import java.util.prefs.Preferences;

/**
 * The LoginPanel class extends JFrame and provides a user interface for login
 * and account creation within the XYZ application. This class interacts with
 * UserController for authentication and manages user preferences.
 * <p>
 * This panel allows users to input their credentials, choose to remember their
 * login state, and access account creation functionalities. It demonstrates
 * the use of CardLayout for switching between different views.
 * <p>
 * Usage:
 * 
 * <pre>
 * LoginPanel loginPanel = new LoginPanel();
 * loginPanel.setVisible(true);
 * </pre>
 *
 * @see UserController
 * @since 1.0
 * @author Sindre Simarud Novi
 */
public class LoginPanel extends JFrame {

    private UserController userController = new UserController();
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel;
    private JTextField userField;
    private JCheckBox rememberMeCheckbox;

    /**
     * Constructs the LoginPanel. It initializes the user interface for logging in
     * and creating new accounts. The panel remembers the user's choice and prefills
     * the username if "Remember Me" was selected in the previous session.
     */
    public LoginPanel() {
        super("User Login");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        mainPanel = new JPanel(cardLayout);
        mainPanel.add(createLoginPanel(), "Login");
        mainPanel.add(new CreateAccountPanel(this, userController), "CreateAccount");

        setContentPane(mainPanel);
        cardLayout.show(mainPanel, "Login");
        loadPreferences();
    }

    /**
     * Loads user preferences such as the last used username and the state of the
     * "Remember Me" checkbox. These preferences are loaded from the system's user
     * preferences store.
     */
    private void loadPreferences() {
        Preferences prefs = Preferences.userNodeForPackage(LoginPanel.class);
        String savedUsername = prefs.get("savedUsername", "");
        boolean rememberMe = prefs.getBoolean("rememberMe", false);
        userField.setText(savedUsername);
        rememberMeCheckbox.setSelected(rememberMe);
    }

    /**
     * Saves user preferences such as the current username and the state of the
     * "Remember Me" checkbox. These preferences are saved to the system's user
     * preferences store.
     *
     * @param username   The username to be saved.
     * @param rememberMe The state of the "Remember Me" checkbox.
     */
    private void savePreferences(String username, boolean rememberMe) {
        Preferences prefs = Preferences.userNodeForPackage(LoginPanel.class);
        if (rememberMe) {
            prefs.put("savedUsername", username);
            prefs.putBoolean("rememberMe", true);
        } else {
            prefs.remove("savedUsername");
            prefs.putBoolean("rememberMe", false);
        }
    }

    /**
     * Creates and returns the login panel. The panel contains fields for username
     * and password input, a "Remember Me" checkbox, and buttons for login and
     * account creation.
     *
     * @return The constructed login JPanel.
     */
    private JPanel createLoginPanel() {
        JPanel loginPanel = new JPanel(new GridLayout(4, 2));
        userField = new JTextField(15);
        JPasswordField passwordField = new JPasswordField(15);
        JButton loginButton = new JButton("Login");
        JButton createAccountButton = new JButton("Create Account");
        rememberMeCheckbox = new JCheckBox("Remember Me");

        loginPanel.add(new JLabel("Username:"));
        loginPanel.add(userField);
        loginPanel.add(new JLabel("Password:"));
        loginPanel.add(passwordField);
        loginPanel.add(rememberMeCheckbox);
        loginPanel.add(new JLabel()); // Empty label for alignment
        loginPanel.add(loginButton);
        loginPanel.add(createAccountButton);

        loginButton.addActionListener(e -> {
            if (userController.authenticate(userField.getText(), passwordField.getPassword())) {
                savePreferences(userField.getText(), rememberMeCheckbox.isSelected());
                dispose();
                new MainFrame().setVisible(true);
            }
        });

        createAccountButton.addActionListener(e -> cardLayout.show(mainPanel, "CreateAccount"));

        return loginPanel;
    }

    /**
     * Switches the view back to the login panel from the account creation panel.
     */
    public void showLoginPanel() {
        cardLayout.show(mainPanel, "Login");
    }

    /**
     * The main method to start the application. It initializes and displays the
     * LoginPanel.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginPanel().setVisible(true));
    }
}
