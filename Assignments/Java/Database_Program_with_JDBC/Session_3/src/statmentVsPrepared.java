
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class statmentVsPrepared {

    // Unsafe method using Statement
    static int deactivateUnsafe(String name) {

        Connection con = null;
        Statement stmt = null;

        int rows = 0;

        try {

            con = GymDb.getConnection();

            stmt = con.createStatement();

            String sql = "UPDATE members SET status='INACTIVE' WHERE full_name='" + name + "'";

            rows = stmt.executeUpdate(sql);

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        } finally {

            try {
                if (stmt != null) stmt.close();
                if (con != null) con.close();

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }

        return rows;
    }

    // Safe method using PreparedStatement
    static int deactivateSafe(String name) {

        Connection con = null;
        PreparedStatement ps = null;

        int rows = 0;

        try {

            con = GymDb.getConnection();

            String sql = "UPDATE members SET status='INACTIVE' WHERE full_name=?";

            ps = con.prepareStatement(sql);

            ps.setString(1, name);

            rows = ps.executeUpdate();

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        } finally {

            try {
                if (ps != null) ps.close();
                if (con != null) con.close();

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }

        return rows;
    }

    public static void main(String[] args) {

        // Test 1: Normal member name
        System.out.println("Unsafe Normal: "
                + deactivateUnsafe("Rahul Patel"));

        System.out.println("Safe Normal: "
                + deactivateSafe("Rahul Patel"));

        // Test 2: SQL Injection input
        String attack = "x' OR '1'='1";

        System.out.println("Unsafe Injection: "
                + deactivateUnsafe(attack));

        System.out.println("Safe Injection: "
                + deactivateSafe(attack));
    }
}

/*
Conclusion:
The unsafe Statement method can change every row
because the input becomes part of the SQL condition.

The PreparedStatement method treats the input as
a normal string value.

Unsafe method changed every row.
*/
