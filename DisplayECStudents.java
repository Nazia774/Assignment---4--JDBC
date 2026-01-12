package jdbcexample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.SQLException;

public class demo {

    public static void main(String[] args) {

        Connection con = null;
        Statement stmt = null;
        PreparedStatement pstmt = null;

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // ✅ DATABASE NAME = sb
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/sb",
                    "root",
                    "Nazia@774"
            );

            // ---------- DELETE ----------
            String deleteSql = "DELETE FROM stud WHERE eno = ?";
            pstmt = con.prepareStatement(deleteSql);
            pstmt.setInt(1, 1);
            int deleted = pstmt.executeUpdate();
            System.out.println(deleted + " row(s) deleted.");
            pstmt.close();

            // ---------- INSERT ----------
            String insertSql =
                    "INSERT INTO stud (roll_no, name, branch, sem) VALUES (?, ?, ?, ?)";
            pstmt = con.prepareStatement(insertSql);

            pstmt.setInt(1, 5);
            pstmt.setString(2, "Sohit");
            pstmt.setString(3, "EC");
            pstmt.setString(4, "VII");

            int inserted = pstmt.executeUpdate();
            System.out.println(inserted + " row(s) inserted.");
            pstmt.close();

            // ---------- UPDATE ----------
            String updateSql = "UPDATE stud SET sem = ? WHERE eno = ?";
            pstmt = con.prepareStatement(updateSql);

            pstmt.setString(1, "V");
            pstmt.setInt(2, 1); // eno value jo exist karta ho

            int updated = pstmt.executeUpdate();
            System.out.println(updated + " row(s) updated.");

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
