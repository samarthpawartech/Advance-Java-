import java.sql.*;

public class UpdateExample {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb",
                "root",
                "password"
            );

            String sql = "UPDATE students SET email=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "samarth_new@gmail.com");
            ps.setInt(2, 1);

            ps.executeUpdate();
            System.out.println("Record Updated Successfully");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
