package jdbcexample;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCConnectionDemo {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college",
                "root",
                "Nazia@774"
            );

            if (con != null) {
                System.out.println("Connection Successful");
            }
        } catch (Exception e) {
            System.out.println("Unable to connect");
            e.printStackTrace();
        }
    }
}
