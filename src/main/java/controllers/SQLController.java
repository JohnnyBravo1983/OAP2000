package team2.oap2000.controllers;

import team2.oap2000.utils.DbConnect;
import java.sql.*;

/**
 * The SQLController class is responsible for executing SQL queries on a
 * database.
 * It uses the DbConnect class to establish a connection with the database and
 * execute queries, either to retrieve data (SELECT queries) or update data
 * (INSERT, UPDATE, DELETE queries).
 * <p>
 * This class is a key component in handling database operations within the
 * application
 * and works in conjunction with the MainFrame class to display or manipulate
 * data.
 * <p>
 * 
 * @see com.oap200.app.views.MainFrame
 * @since 1.0
 * @author Sindre Simarud Novi
 */
public class SQLController {

    /**
     * Executes an SQL query and returns the result.
     * <p>
     * This method can handle both query types (for fetching data) and update
     * types (for inserting, updating, and deleting data). For query types, it
     * returns the fetched data as a String. For update types, it returns the number
     * of rows affected by the query.
     *
     * @param query The SQL query to be executed.
     * @return A String representing the result of the query execution.
     * @throws Exception If there is an error in executing the query or connecting
     *                   to the database.
     */
    public String executeQuery(String query) throws Exception {
        StringBuilder result = new StringBuilder();
        try (DbConnect dbConnect = new DbConnect();
                Connection conn = dbConnect.getConnection();
                Statement stmt = conn.createStatement()) {

            if (query.trim().toLowerCase().startsWith("select")) {
                try (ResultSet rs = stmt.executeQuery(query)) {
                    ResultSetMetaData rsmd = rs.getMetaData();
                    int columnsNumber = rsmd.getColumnCount();
                    while (rs.next()) {
                        for (int i = 1; i <= columnsNumber; i++) {
                            if (i > 1)
                                result.append(", ");
                            result.append(rs.getString(i));
                        }
                        result.append("\n");
                    }
                }
            } else {
                int count = stmt.executeUpdate(query);
                result.append(count).append(" rows affected.");
            }
        } catch (SQLException | ClassNotFoundException e) {
            return "Error executing query: " + e.getMessage();
        }
        return result.toString();
    }
}
