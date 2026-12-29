import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class task_4 {

    // Add Member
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

    // Renew Plan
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

    // Delete Member
    static int deleteMember(int memberId) {

        Connection con = null;
        PreparedStatement ps = null;

        int rows = 0;

        try {
            con = GymDb.getConnection();

            String sql = "DELETE FROM members WHERE member_id = ?";

            ps = con.prepareStatement(sql);

            ps.setInt(1, memberId);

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

        // Step 1: Add three members
        System.out.println("Member 1 Added: " +
                addMember("Rahul Patel", "Ahmedabad", "MONTHLY", 1200));

        System.out.println("Member 2 Added: " +
                addMember("Priya Shah", "Surat", "QUARTERLY", 1800));

        System.out.println("Member 3 Added: " +
                addMember("Amit Mehta", "Vadodara", "ANNUAL", 2500));

        // Step 2: Renew member ID 2
        int renew = renewPlan(2, "ANNUAL", 2500);

        if (renew > 0) {
            System.out.println("Member ID 2: Plan renewed");
        } else {
            System.out.println("Member ID 2: Not found");
        }

        // Step 3: Delete member ID 10
        int delete1 = deleteMember(10);

        if (delete1 > 0) {
            System.out.println("Member ID 10: Deleted");
        } else {
            System.out.println("Member ID 10: Not found");
        }

        // Step 4: Delete member ID 999
        int delete2 = deleteMember(999);

        if (delete2 > 0) {
            System.out.println("Member ID 999: Deleted");
        } else {
            System.out.println("Member ID 999: Not found");
        }
    }
}