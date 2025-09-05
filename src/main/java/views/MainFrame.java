package team2.oap2000.views;

import team2.oap2000.utils.ButtonBuilder;
import team2.oap2000.controllers.ProductController;
import team2.oap2000.controllers.SQLController;
import team2.oap2000.models.ProductsDAO;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.Dialog.ModalityType;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.prefs.Preferences;

/**
 * The MainFrame class extends JFrame and serves as the main window for the
 * application. It provides a comprehensive interface for managing products,
 * orders, employees, payments, customers, and generating reports.
 * <p>
 * This class utilizes a BorderLayout to organize its components, with different
 * management panels accessible via buttons. It also includes functionality to
 * execute SQL queries and display results. The frame's position and size are
 * remembered across sessions using system preferences.
 * <p>
 * Usage:
 * 
 * <pre>
 * MainFrame mainFrame = new MainFrame();
 * mainFrame.setVisible(true);
 * </pre>
 * 
 * @see ProductController
 * @see SQLController
 * @since 1.0
 * @author Sindre Simarud Novi
 */
public class MainFrame extends JFrame {

    private JTextArea textArea;
    private Preferences prefs = Preferences.userNodeForPackage(MainFrame.class);
    private JTextArea sqlResultArea;
    private ScheduledExecutorService executor;
    private ProductController productController;
    private final String X_POS_KEY = "xPos";
    private final String Y_POS_KEY = "yPos";
    private final String WIDTH_KEY = "width";
    private final String HEIGHT_KEY = "height";
    private final String MAXIMIZED_KEY = "maximized";
    private SQLController sqlController;
    private JTextArea sqlQueryArea;

    /**
     * Constructs the MainFrame with all its components and functionalities.
     * It initializes the layout, adds UI elements, sets up the window listener,
     * and schedules regular checks for low stock items. This is the main entry
     * point
     * for creating the application's main window.
     */
    public MainFrame() {
        setTitle("Swing MainFrame");
        setSize(1200, 800);
        setLayout(new BorderLayout());

        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        initPosition();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                storePosition();
            }
        });

        JPanel topPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        addTopPanelButtons(topPanel, gbc);

        add(topPanel, BorderLayout.NORTH);

        sqlResultArea = new JTextArea(10, 30);
        sqlResultArea.setEditable(false);
        JScrollPane sqlResultScrollPane = new JScrollPane(sqlResultArea);

        JButton openSqlDialogButton = new JButton("Execute SQL");
        openSqlDialogButton.addActionListener(e -> initSqlDialog());

        JPanel sqlPanel = new JPanel(new BorderLayout());
        sqlPanel.add(openSqlDialogButton, BorderLayout.NORTH);
        sqlPanel.add(sqlResultScrollPane, BorderLayout.CENTER);
        add(sqlPanel, BorderLayout.SOUTH);

        this.sqlController = new SQLController();

        productController = new ProductController(new ProductsDAO());

        executor = Executors.newScheduledThreadPool(1);
        executor.scheduleAtFixedRate(this::checkAndNotifyLowStock, 0, 1, TimeUnit.HOURS);
    }

    private void addTopPanelButtons(JPanel panel, GridBagConstraints gbc) {
        addButton(panel, gbc, 0, "Product Management", () -> openProductManagementPanel());
        addButton(panel, gbc, 1, "Order Management", () -> openOrderManagementPanel());
        addButton(panel, gbc, 2, "Employee Management", () -> openEmployeeManagementPanel());
        addButton(panel, gbc, 3, "Payment Management", () -> openPaymentManagementPanel());
        addButton(panel, gbc, 4, "Customer Management", () -> openCustomerManagementPanel());
        addButton(panel, gbc, 5, "Reports", () -> openReportManagementPanel());
    }

    /**
     * Adds a button to the top panel of the MainFrame.
     *
     * @param panel  The panel to which the button is added.
     * @param gbc    The GridBagConstraints object defining button layout
     *               constraints.
     * @param gridx  The gridx position for the button.
     * @param text   The text to display on the button.
     * @param action The action to perform when the button is clicked.
     */
    private void addButton(JPanel panel, GridBagConstraints gbc, int gridx, String text, Runnable action) {
        gbc.gridx = gridx;
        gbc.gridy = 0;
        JButton button = ButtonBuilder.createStyledButton(text, action);
        panel.add(button, gbc);
    }

    /**
     * Initializes the SQL dialog for executing SQL queries.
     * This dialog provides a text area for entering the query and a button to
     * execute it. The dialog is modal, preventing interaction with the main frame
     * while it is open.
     */
    private void initSqlDialog() {
        JDialog sqlDialog = new JDialog(this, "Execute SQL Query", ModalityType.APPLICATION_MODAL);
        sqlDialog.setLayout(new BorderLayout());
        sqlQueryArea = new JTextArea(5, 30);
        JScrollPane sqlQueryScrollPane = new JScrollPane(sqlQueryArea);
        sqlDialog.add(sqlQueryScrollPane, BorderLayout.CENTER);

        sqlDialog.revalidate();
        sqlDialog.repaint();

        JButton executeSqlButton = new JButton("Execute SQL");
        executeSqlButton.addActionListener(e -> {
            try {
                executeSqlQuery();
                sqlDialog.dispose();
            } catch (Exception e1) {
                e1.printStackTrace();
            }
        });

        sqlDialog.add(executeSqlButton, BorderLayout.SOUTH);
        sqlDialog.pack();
        sqlDialog.setLocationRelativeTo(this);
        sqlDialog.setVisible(true);
    }

    /**
     * Executes the SQL query entered in the sqlQueryArea.
     * Displays the result in a new dialog or an error message if the query fails.
     *
     * @throws Exception if there is an error executing the SQL query.
     */
    private void executeSqlQuery() throws Exception {
        String sqlQuery = sqlQueryArea.getText().trim();
        if (sqlQuery.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a SQL query.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String result = sqlController.executeQuery(sqlQuery);
            displayResultInDialog(result);
        } catch (Exception e) {
            displayResultInDialog("Error executing SQL query: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Displays the SQL query result in a dialog. The dialog includes a text area
     * to show the result and options to save the result to a file.
     *
     * @param result The result string from the SQL query execution to be displayed.
     */
    private void displayResultInDialog(String result) {
        JDialog resultDialog = new JDialog(this, "SQL Query Result", ModalityType.APPLICATION_MODAL);
        JTextArea resultTextArea = new JTextArea(10, 30);
        resultTextArea.setText(result);
        resultTextArea.setEditable(false);
        JScrollPane resultScrollPane = new JScrollPane(resultTextArea);

        resultDialog.setLayout(new BorderLayout());
        resultDialog.add(resultScrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("Save As");
        JComboBox<String> fileTypeComboBox = new JComboBox<>(new String[] { "CSV", "TXT" });

        // Add ActionListener to the JComboBox
        fileTypeComboBox.addActionListener(e -> {
            resultDialog.revalidate();
            resultDialog.repaint();
        });

        saveButton
                .addActionListener(e -> saveResultToFile(resultTextArea, (String) fileTypeComboBox.getSelectedItem()));
        buttonPanel.add(fileTypeComboBox);
        buttonPanel.add(saveButton);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> resultDialog.dispose());
        buttonPanel.add(closeButton);

        resultDialog.add(buttonPanel, BorderLayout.SOUTH);

        resultDialog.pack();
        resultDialog.setLocationRelativeTo(this);
        resultDialog.setVisible(true);
    }

    private void saveResultToFile(JTextArea textArea, String fileType) {
        JFileChooser fileChooser = new JFileChooser();
        FileNameExtensionFilter filter;
        if ("CSV".equals(fileType)) {
            filter = new FileNameExtensionFilter("CSV Files", "csv");
        } else {
            filter = new FileNameExtensionFilter("Text Files", "txt");
        }
        fileChooser.setFileFilter(filter);

        int choice = fileChooser.showSaveDialog(this);
        if (choice != JFileChooser.APPROVE_OPTION)
            return;

        File fileToSave = new File(fileChooser.getSelectedFile().getPath() + "." + fileType.toLowerCase());
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileToSave))) {
            writer.write(textArea.getText());
            JOptionPane.showMessageDialog(this, "File saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to save the file.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * Checks for low stock items and notifies the user.
     * This method is scheduled to run at regular intervals.
     */
    private void checkAndNotifyLowStock() {
        try {
            List<String> lowStockItems = productController.checkLowStock();
            if (!lowStockItems.isEmpty()) {
                SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(this,
                        "Low stock for items: " + String.join(", ", lowStockItems)));
            } else {
                SwingUtilities
                        .invokeLater(() -> JOptionPane.showMessageDialog(this, "All items have sufficient stock."));
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            SwingUtilities.invokeLater(
                    () -> JOptionPane.showMessageDialog(this, "Failed to check for low stock due to a database error.",
                            "Database Error", JOptionPane.ERROR_MESSAGE));
        }
    }

    /**
     * Initializes the position of the MainFrame based on stored preferences.
     */
    private void initPosition() {
        int lastX = prefs.getInt(X_POS_KEY, -1);
        int lastY = prefs.getInt(Y_POS_KEY, -1);
        int lastWidth = prefs.getInt(WIDTH_KEY, -1);
        int lastHeight = prefs.getInt(HEIGHT_KEY, -1);
        boolean wasMaximized = prefs.getBoolean(MAXIMIZED_KEY, false);

        setInitialPosition(lastX, lastY, lastWidth, lastHeight, wasMaximized);
    }

    private void setInitialPosition(int x, int y, int width, int height, boolean maximized) {
        if (x != -1 && y != -1) {
            setLocation(x, y);
        } else {
            setLocationRelativeTo(null);
        }

        if (width != -1 && height != -1) {
            setSize(width, height);
        }

        if (maximized) {
            setExtendedState(JFrame.MAXIMIZED_BOTH);
        }
    }

    private void storePosition() {
        prefs.putInt(X_POS_KEY, getX());
        prefs.putInt(Y_POS_KEY, getY());
        prefs.putInt(WIDTH_KEY, getWidth());
        prefs.putInt(HEIGHT_KEY, getHeight());
        prefs.putBoolean(MAXIMIZED_KEY, (getExtendedState() & JFrame.MAXIMIZED_BOTH) == JFrame.MAXIMIZED_BOTH);
    }

    private void openProductManagementPanel() {
        openManagementPanel("Product Management", new ProductManagementPanel(this));
    }

    private void openOrderManagementPanel() {
        openManagementPanel("Order Management", new OrderManagementPanel(this));
    }

    private void openEmployeeManagementPanel() {
        openManagementPanel("Employee Management", new EmployeeManagementPanel(this));
    }

    private void openPaymentManagementPanel() {
        openManagementPanel("Payment Management", new PaymentManagementPanel(this));
    }

    private void openCustomerManagementPanel() {
        openManagementPanel("Customer Management", new CustomerManagementPanel(this));
    }

    private void openReportManagementPanel() {
        openManagementPanel("Reports", new ReportManagementPanel());
    }

    /**
     * Opens a management panel based on the specified title and panel.
     * This method is responsible for displaying different management panels
     * like Product, Order, Employee, Payment, Customer, and Report Management.
     *
     * @param title The title of the management panel.
     * @param panel The panel to be displayed inside the frame.
     */
    private void openManagementPanel(String title, JPanel panel) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame(title);
            frame.setContentPane(panel);
            frame.setSize(600, 400);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    /**
     * The main method to start the application. It initializes and displays the
     * MainFrame. This method serves as the entry point of the application.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
        });
    }
}
