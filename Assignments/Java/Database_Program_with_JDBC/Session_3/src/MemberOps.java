import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MemberOps {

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
                if (ps != null) {
                    ps.close();
                }

                if (con != null) {
                    con.close();
                }

            } catch (SQLException e) {
                System.out.println("Close Error: " + e.getMessage());
            }
        }

        return rows;
    }

    public static void main(String[] args) {

        System.out.println("Member 1 Rows Added: "
                + addMember("Rahul Patel", "Ahmedabad", "MONTHLY", 1200));

        System.out.println("Member 2 Rows Added: "
                + addMember("Priya Shah", "Surat", "QUARTERLY", 1800));

        System.out.println("Member 3 Rows Added: "
                + addMember("Amit Mehta", "Vadodara", "ANNUAL", 2500));
    }
}