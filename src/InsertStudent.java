
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertStudent {
    public static void main(String[] args) {
       
        String url = "jdbc:mysql://localhost:3306/Student";
        String user = "root";
        String password = "10@20"; 

        try {
            
            Connection conn = DriverManager.getConnection(url, user, password);
            
            
            Statement stmt = conn.createStatement();

       
            String sql = "INSERT INTO student_details (id, name, age, course) " +
                         "VALUES (1, ' Shishir Shetty', 50, 'Computer Science')";

         
            int rowsAffected = stmt.executeUpdate(sql);

            if (rowsAffected > 0) {
                System.out.println("Record inserted successfully!");
            }stmt.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Error inserting record.");
            e.printStackTrace();
        }
    }
}