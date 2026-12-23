package jdbc;
import java.sql.*;

public class jdbc {
    



    public static void main(String[] args) {
        try {
            // Connect to MySQL
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college",
                "root",
                "sakshiSQL13"
            );

            System.out.println("MySQL Connected Successfully!");

            con.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "sakshiSQL13";

        String query =
            "INSERT INTO Student VALUES (?, ?, ?)";

        try (
            Connection con =
                DriverManager.getConnection(url, user, password);

            PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setInt(1, 101);
            ps.setString(2, "Sakshi");
            ps.setInt(3, 99);

            int rows = ps.executeUpdate();

            System.out.println(rows + " student inserted");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    
}
