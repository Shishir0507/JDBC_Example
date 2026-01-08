import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Update {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/Student";
        String user = "root";
        String password = "10@20";

        String sql = "UPDATE student_details SET course = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "Data Science"); 
            pstmt.setInt(2, 1);               
    
            int rowsUpdated = pstmt.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Update successful! Student record updated.");
            } else {
                System.out.println("No student found with the given ID.");
            }
            } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}