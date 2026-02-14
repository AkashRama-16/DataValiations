package base;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import utils.SQLServerDBUtils;

import java.sql.Connection;

public class Base {

    protected Connection con;

    @BeforeTest
    public void DBConnection() throws Exception {
        con = SQLServerDBUtils.getConnection();
        System.out.println("DB Connection Established");
    }

    @AfterTest
    public void closeConnection() throws Exception {
        if (con != null && !con.isClosed()) {
            con.close();
            System.out.println("DB Connection Closed");
        }
    }
}
