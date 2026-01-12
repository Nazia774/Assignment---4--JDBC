package jdbcexample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateInsertStudents {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college",
                "root",
                "Nazia@774"
            );

            Statement stmt = con.createStatement();

            String createTable =
                "CREATE TABLE IF NOT EXISTS Students (" +
                "id INT PRIMARY KEY, " +
                "name VARCHAR(50), " +
                "branch VARCHAR(10), " +
                "semester INT, " +
                "percentage FLOAT, " +
                "year_of_passing INT)";

            stmt.execute(createTable);

            String insert =
                "INSERT INTO Students VALUES " +
                "(1,'Amit','CSE',7,75,2024)," +
                "(2,'Ravi','EC',7,80,2025)," +
                "(3,'Sita','Civil',6,70,2024)";

            stmt.executeUpdate(insert);

            System.out.println("Table created and records inserted");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
