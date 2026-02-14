package utils;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class SQLServerDBUtils {

    private static final String URL =
            "jdbc:sqlserver://localhost:1433;"
                    + "databaseName=AdventureWorks2022;"
                    + "encrypt=true;"
                    + "trustServerCertificate=true;";

    private static final String USER = "metric_user";
    private static final String PASSWORD = "Metric@123";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static BigDecimal executeMetricQuery(Connection con, String query)
            throws Exception {

        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        BigDecimal value = null;

        if (rs.next()) {
            value = rs.getBigDecimal(1);
        }

        rs.close();
        stmt.close();

        return value;
    }
}