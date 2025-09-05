package team2.oap2000.views;

import team2.oap2000.controllers.UserController;
import team2.oap2000.utils.customExceptions.UsernameNotFoundException;

import javax.swing.*;
import java.awt.*;

/**
 * The CreateAccountPanel class extends JPanel and is responsible for providing
 * a user interface to create a new user account.
 * <p>
 * This panel includes input fields for username and password and buttons to
 * create a new account or cancel the operation. It interacts with the
 * UserController
 * to manage account creation logic and uses the LoginPanel to navigate back to
 * the
 * login view.
 * <p>
 * Usage:
 * 
 * <pre>
 * CreateAccountPanel accountPanel = new CreateAccountPanel(loginPanel, userController);
 * </pre>
 * 
 * @since 1.0
 * @author Sindre Simarud Novi
 */
public class CreateAccountPanel extends JPanel {
    private LoginPanel loginPanel;
    private UserController userController;

    /**
     * Constructs a CreateAccountPanel with references to the LoginPanel and
     * UserController.
     * It initializes the user interface elements for account creation.
     *
     * @param loginPanel     The LoginPanel instance to allow navigation back to the
     *                       login screen.
     * @param userController The UserController instance to handle account creation
     *                       logic.
     */
    public CreateAccountPanel(LoginPanel loginPanel, UserController userController) {
        this.loginPanel = loginPanel;
        this.userController = userController;
        setLayout(new GridLayout(5, 2));
        initializeUI();
    }

    /**
     * Initializes the user interface components for the account creation panel.
     * This includes setting up text fields for username and password, and buttons
     * for creating an account and canceling the operation. It also defines the
     * action
     * listeners for these buttons.
     */
    private void initializeUI() {
        JTextField newUserField = new JTextField(15);
        JPasswordField newPasswordField = new JPasswordField(15);
        JButton createButton = new JButton("Create Account");
        JButton cancelButton = new JButton("Cancel");

        add(new JLabel("Username:"));
        add(newUserField);
        add(new JLabel("Password:"));
        add(newPasswordField);
        add(createButton);
        add(cancelButton);

        createButton.addActionListener(e -> {
            try {
                if (userController.createAccount(newUserField.getText(), newPasswordField.getPassword())) {
                    JOptionPane.showMessageDialog(this,
                            "Account created successfully",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    loginPanel.showLoginPanel();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Failed to create an account",
                            "Account Creation Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } catch (HeadlessException e1) {
                e1.printStackTrace();
            } catch (UsernameNotFoundException e1) {
                e1.printStackTrace();
            }
        });

        cancelButton.addActionListener(e -> loginPanel.showLoginPanel());
    }
}
