import java.sql.*;

public class main11 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "password";

        try (Connection con = DriverManager.getConnection(url, user, pass)) {
            // Insert
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Singer VALUES (?, ?, ?)");
            ps.setInt(1, 1);
            ps.setString(2, "Arijit Singh");
            ps.setString(3, "Kolkata");
            ps.executeUpdate();

            // Update
            ps = con.prepareStatement("UPDATE Singer SET City=? WHERE Singer_id=?");
            ps.setString(1, "Mumbai");
            ps.setInt(2, 1);
            ps.executeUpdate();

            // Delete
            ps = con.prepareStatement("DELETE FROM Singer WHERE Singer_id=?");
            ps.setInt(1, 1);
            ps.executeUpdate();

            System.out.println("Insert, Update, Delete done successfully.");
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
