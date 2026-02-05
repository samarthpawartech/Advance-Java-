import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertExample {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb",
                "root",
                "password"
            );

            String sql = "INSERT INTO students (id, name, email) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 1);
            ps.setString(2, "Samarth");
            ps.setString(3, "samarth@gmail.com");

            ps.executeUpdate();
            System.out.println("Record Inserted Successfully");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}