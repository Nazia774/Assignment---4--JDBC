package jdbcexample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class UpdateCSEPercentage {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college",
                "root",
                "Nazia@774"
            );

            Statement stmt = con.createStatement();

            String update =
                "UPDATE Students SET percentage = percentage + (percentage * 0.05) " +
                "WHERE branch = 'CSE'";

            int rows = stmt.executeUpdate(update);
            System.out.println(rows + " records updated");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
