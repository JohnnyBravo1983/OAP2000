package team2.oap2000.utils;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JRadioButton;
import javax.swing.SwingConstants;

/**
 * The ButtonBuilder class provides static methods to create various styled
 * JButton and JRadioButton components for use throughout the application.
 * <p>
 * 
 * @since 1.0
 * @author Sindre Simarud Novi
 */
public class ButtonBuilder {

    /**
     * Creates a styled JButton with an icon and specific text.
     * <p>
     * Author: Sindre Simarud Novi
     *
     * @param text   The text to display on the button.
     * @param action The action to perform when the button is clicked.
     * @return A styled JButton with an icon.
     */
    public static JButton createStyledButton(String text, Runnable action) {
        ImageIcon buttonIcon = new ImageIcon(ButtonBuilder.class.getResource("/imgs/production-icon-19.png"));
        Image resizedImage = buttonIcon.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        ImageIcon buttonIconResized = new ImageIcon(resizedImage);

        JButton button = new JButton(text, buttonIconResized);

        button.setForeground(Color.BLACK); // Set text color
        button.setBackground(new Color(255, 255, 255)); // Set background color
        button.setBorderPainted(true); // Remove border
        button.setHorizontalAlignment(SwingConstants.LEFT); // Align text to the left of the icon
        button.setPreferredSize(new Dimension(200, 25)); // Set the desired width and height

        button.addActionListener(e -> {
            if (action != null) {
                action.run();
            }
        });
        return button;
    }

    /**
     * Creates a blue 'Back' JButton with a specified action.
     * <p>
     * Author: Johnny
     *
     * @param action The action to perform when the button is clicked.
     * @return A blue 'Back' JButton.
     */
    public static JButton createBlueBackButton(Runnable action) {
        JButton backButton = new JButton("Back");
        backButton.setForeground(Color.WHITE); // Set text color to white
        backButton.setBackground(Color.BLUE); // Set background color to blue
        backButton.setBorderPainted(false); // Remove border
        backButton.setPreferredSize(new Dimension(100, 20)); // Set a specific size
        backButton.addActionListener(e -> {
            if (action != null) {
                action.run();
            }
        });
        return backButton;
    }

    /**
     * Creates a red 'Logout' JButton with a specified action.
     * <p>
     * Author: Johnny
     * 
     * @param action The action to perform when the button is clicked.
     * @return A red 'Logout' JButton.
     */
    public static JButton createRedLogoutButton(Runnable action) {
        JButton backButton = new JButton("Logout");
        backButton.setForeground(Color.WHITE); // Set text color to white
        backButton.setBackground(Color.RED); // Set background color to red
        backButton.setBorderPainted(false); // Remove border
        backButton.setPreferredSize(new Dimension(100, 20)); // Set a specific size
        backButton.addActionListener(e -> {
            if (action != null) {
                action.run();
            }
        });
        return backButton;
    }

    /**
     * Creates a 'Update' JButton with a specified action.
     * <p>
     * Author: Sebastian
     * 
     * @param action The action to perform when the button is clicked.
     * @return An 'Update' JButton.
     */
    public static JButton createUpdateButton(Runnable action) {
        JButton updateButton = new JButton("Update");
        updateButton.setForeground(Color.WHITE); // Set text color to white
        updateButton.setBackground(Color.BLACK); // Set background color to red
        updateButton.setBorderPainted(false); // Remove border
        updateButton.setPreferredSize(new Dimension(100, 20)); // Set a specific size
        updateButton.addActionListener(e -> {
            if (action != null) {
                action.run();
            }
        });
        return updateButton;
    }

    /**
     * Creates a generic JButton with specified text and action.
     * <p>
     * Author: Dirkje Jansje van der Poel
     * 
     * @param buttonText The text to display on the button.
     * @param action     The action to perform when the button is clicked.
     * @return A generic JButton.
     */
    public static JButton createButton(String buttonText, Runnable action) {
        JButton button = new JButton(buttonText); // Create button with text
        button.setForeground(Color.WHITE); // Set text color to white
        button.setBackground(Color.BLACK); // Set background color to black
        button.setBorderPainted(false); // Remove border
        button.setPreferredSize(new Dimension(100, 20)); // Set a specific size
        button.addActionListener(e -> {
            if (action != null) {
                action.run();
            }
        });
        return button;
    }

    /**
     * Creates a 'View All' JButton with a specified action.
     * <p>
     * Author: Sebastian
     * 
     * @param action The action to perform when the button is clicked.
     * @return A 'View All' JButton.
     */
    public static JButton createViewButton(Runnable action) {
        JButton viewButton = new JButton("View All");
        viewButton.setForeground(Color.WHITE); // Set text color to white
        viewButton.setBackground(Color.BLACK); // Set background color to red
        viewButton.setBorderPainted(false); // Remove border
        viewButton.setPreferredSize(new Dimension(100, 20)); // Set a specific size
        viewButton.addActionListener(e -> {
            if (action != null) {
                action.run();
            }
        });
        return viewButton;
    }

    /**
     * Creates an 'Add' JButton with a specified action.
     * <p>
     * Author: Sebastian
     * 
     * @param action The action to perform when the button is clicked.
     * @return An 'Add' JButton.
     */
    public static JButton createAddButton(Runnable action) {
        JButton addButton = new JButton("Add");
        addButton.setForeground(Color.WHITE); // Set text color to white
        addButton.setBackground(Color.BLACK); // Set background color to red
        addButton.setBorderPainted(false); // Remove border
        addButton.setPreferredSize(new Dimension(100, 20)); // Set a specific size
        addButton.addActionListener(e -> {
            if (action != null) {
                action.run();
            }
        });
        return addButton;
    }

    /**
     * Creates a 'Delete' JButton with a specified action.
     * <p>
     * Author: Sebastian
     * 
     * @param action The action to perform when the button is clicked.
     * @return A 'Delete' JButton.
     */
    public static JButton createDeleteButton(Runnable action) {
        JButton deleteButton = new JButton("Delete");
        deleteButton.setForeground(Color.WHITE); // Set text color to white
        deleteButton.setBackground(Color.BLACK); // Set background color to red
        deleteButton.setBorderPainted(false); // Remove border
        deleteButton.setPreferredSize(new Dimension(100, 20)); // Set a specific size
        deleteButton.addActionListener(e -> {
            if (action != null) {
                action.run();
            }
        });
        return deleteButton;
    }

    /**
     * Creates a 'Search' JButton with a specified action.
     * <p>
     * Author: Sebastian
     * 
     * @param action The action to perform when the button is clicked.
     * @return A 'Search' JButton.
     */
    public static JButton createSearchButton(Runnable action) {
        JButton searchButton = new JButton("Search");
        searchButton.setForeground(Color.WHITE); // Set text color to white
        searchButton.setBackground(Color.BLACK); // Set background color to red
        searchButton.setBorderPainted(false); // Remove border
        searchButton.setPreferredSize(new Dimension(150, 20)); // Set a specific size
        searchButton.addActionListener(e -> {
            if (action != null) {
                action.run();
            }
        });
        return searchButton;
    }

    /**
     * Creates a 'Search' JButton with a specified action and specific size.
     * <p>
     * Author: Kristian
     * 
     * @param action The action to perform when the button is clicked.
     * @return A 'Search' JButton with a specific size.
     */
    public static JButton createSearchNumberButton(Runnable action) {
        JButton searchNumberButton = new JButton("Search");
        searchNumberButton.setForeground(Color.WHITE); // Set text color to white
        searchNumberButton.setBackground(Color.BLACK); // Set background color to red
        searchNumberButton.setBorderPainted(false); // Remove border
        searchNumberButton.setPreferredSize(new Dimension(160, 20)); // Set a specific size
        searchNumberButton.addActionListener(e -> {
            if (action != null) {
                action.run();
            }
        });
        return searchNumberButton;
    }

    /**
     * Creates a styled JRadioButton with specified text and selection status.
     * <p>
     * Author: Dirkje Jansje van der Poel
     * 
     * @param text     The text to display on the radio button.
     * @param selected The initial selection status of the radio button.
     * @return A styled JRadioButton.
     */
    public static JRadioButton createStyledRadioButton(String text, boolean selected) {
        JRadioButton radioButton = new JRadioButton(text, selected);
        return radioButton;
    }
}
