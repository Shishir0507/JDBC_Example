import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class Prepared {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/Student";
        String user = "root";
        String password = "10@20"; 

        String sql = "INSERT INTO student_details (id, name, age, course) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, 2);               
            pstmt.setString(2, "Krishnam"); 
            pstmt.setInt(3, 22);        
            pstmt.setString(4, "Cybersecurity");
            pstmt.executeUpdate();          
            pstmt.setInt(1, 3);
            pstmt.setString(2, "Shivang Shukla");
            pstmt.setInt(3, 19);
            pstmt.setString(4, "AI & ML");
            pstmt.executeUpdate();           
            System.out.println("Multiple records inserted securely");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}