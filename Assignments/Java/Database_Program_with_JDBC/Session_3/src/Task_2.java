import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Task_2 {

    static int addMember(String fullName, String city, String plan, double monthlyFee) {

        Connection con = null;
        PreparedStatement ps = null;

        int rows = 0;

        try {
            con = GymDb.getConnection();

            String sql = "INSERT INTO members (full_name, city, plan, monthly_fee) VALUES (?, ?, ?, ?)";

            ps = con.prepareStatement(sql);

            ps.setString(1, fullName);
            ps.setString(2, city);
            ps.setString(3, plan);
            ps.setDouble(4, monthlyFee);

            rows = ps.executeUpdate();

            return rows;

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

    // Update member plan
    static int renewPlan(int memberId, String newPlan, double newFee) {

        Connection con = null;
        PreparedStatement ps = null;

        int rows = 0;

        try {
            con = GymDb.getConnection();

            String sql = "UPDATE members SET plan = ?, monthly_fee = ? WHERE member_id = ?";

            ps = con.prepareStatement(sql);

            ps.setString(1, newPlan);
            ps.setDouble(2, newFee);
            ps.setInt(3, memberId);

            rows = ps.executeUpdate();

            return rows;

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

        // Test 1: Existing member
        int result1 = renewPlan(1, "ANNUAL", 2500);

        if (result1 > 0) {
            System.out.println("Plan renewed");
        }

        // Test 2: Non-existing member
        int result2 = renewPlan(999, "MONTHLY", 1200);

        if (result2 == 0) {
            System.out.println("No member found with id 999");
        }
    }
}