import java.sql.*;

public class DeleteExample {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb",
                "root",
                "password"
            );

            String sql = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 1);
            ps.executeUpdate();

            System.out.println("Record Deleted Successfully");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
