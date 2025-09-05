package team2.oap2000.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * The DbConnect class manages the database connection to the MySQL server.
 * It encapsulates the details of connecting to the database and provides
 * methods
 * to get and close the connection.
 * <p>
 * This class implements the AutoCloseable interface, allowing it to be used
 * in try-with-resources statements for automatic resource management.
 * <p>
 * Usage:
 * 
 * <pre>
 * try (DbConnect dbConnect = new DbConnect()) {
 *     Connection conn = dbConnect.getConnection();
 *     // Use the connection
 * } catch (SQLException | ClassNotFoundException e) {
 *     e.printStackTrace();
 * }
 * </pre>
 * 
 * @since 1.0
 * @author Sindre Simarud Novi
 */
public class DbConnect implements AutoCloseable {
    private String dbUrl = "jdbc:mysql://localhost:3306/classicmodels";
    private String user = "root";
    private String pass = "";
    // TODO: Change username and pw to student
    private Connection myConnection;

    /**
     * Constructs a DbConnect object and establishes a database connection.
     * It loads the MySQL JDBC driver and connects to the database using the
     * specified
     * URL, username, and password.
     *
     * @throws SQLException           If there is an issue connecting to the
     *                                database.
     * @throws ClassNotFoundException If the JDBC driver class is not found.
     */
    public DbConnect() throws SQLException, ClassNotFoundException {
        // Load JDBC driver
        Class.forName("com.mysql.cj.jdbc.Driver");
        // Establish connection
        myConnection = DriverManager.getConnection(dbUrl, user, pass);
    }

    /**
     * Retrieves the active database connection.
     *
     * @return The current Connection object.
     */
    public Connection getConnection() {
        return myConnection;
    }

    /**
     * Closes the database connection if it is open.
     *
     * @throws SQLException If an error occurs while closing the connection.
     */
    @Override
    public void close() throws SQLException {
        if (myConnection != null && !myConnection.isClosed()) {
            myConnection.close();
        }
    }
}
