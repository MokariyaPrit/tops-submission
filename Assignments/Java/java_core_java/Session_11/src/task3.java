
public class task3 {

    public static void main(String[] args) {

        // 1. Regular Member
        Member m1 = new RegularMember(
                101, "Darshana", "Ahmedabad", 1500);

        // 2. Student Members
        StudentMember s1 = new StudentMember(
                102, "Riya", "Ahmedabad", 1500, "SVGU");

        StudentMember s2 = new StudentMember(
                103, "Priya", "Rajkot", 1500, "GLS University");

        // 3. Premium Members
        PremiumMember p1 = new PremiumMember(
                104, "Amit", "Surat", 1500, 201, "Rahul");

        PremiumMember p2 = new PremiumMember(
                105, "Neha", "Vadodara", 1500, 202, "Karan");

        // 4. VIP Member
        VipMember v1 = new VipMember(
                106, "Karan", "Ahmedabad",
                1500, 203, "Amit Trainer", true);

        // Store all six members
        Member[] all = {m1, s1, s2, p1, p2, v1};

        // Display all members and monthly charges
        System.out.println("===== GYM MEMBERS =====");

        double total = 0;

        for (Member m : all) {

            System.out.println("\nMember Name: " + m.getName());
            System.out.println("Monthly Charge: ₹" + m.monthlyCharge());

            total += m.monthlyCharge();
        }

        System.out.println("\n===== TOTAL MONTHLY COLLECTION =====");
        System.out.println("Total: ₹" + total);
    }
}
