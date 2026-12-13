
public class task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        // Create Regular Member
        Member m1 = new RegularMember(
                101, "Darshana", "Ahmedabad", 1500);

        // Create Student Members
        StudentMember s1 = new StudentMember(
                102, "Riya", "Ahmedabad", 1500, "SVGU");

        StudentMember s2 = new StudentMember(
                103, "Priya", "Rajkot", 1500, "GLS University");

        // Create Premium Members
        PremiumMember p1 = new PremiumMember(
                104, "Amit", "Surat", 1500, 201, "Rahul");

        PremiumMember p2 = new PremiumMember(
                105, "Neha", "Vadodara", 1500, 202, "Karan");

        // Create VIP Member
        VipMember v1 = new VipMember(
                106, "Karan", "Ahmedabad",
                1500, 203, "Amit Trainer", true);

        // Create two Locker Rentals
        LockerRental l1 = new LockerRental("Locker A");
        LockerRental l2 = new LockerRental("Locker B");

        // Store all 6 members and 2 rentals
        Billable[] bills = {
            m1, s1, s2, p1, p2, v1, l1, l2
        };

        // Display all bills
        System.out.println("===== GYM BILLING DETAILS =====");

        double grandTotal = 0;

        for (Billable b : bills) {

            System.out.println("\nBill Label: " + b.billLabel());

            System.out.println(
                    "Monthly Charge: ₹" + b.monthlyCharge());

            grandTotal += b.monthlyCharge();
        }

        // Display Grand Total
        System.out.println("\n===== GRAND TOTAL =====");

        System.out.println("Total Monthly Collection: ₹" + grandTotal);
    }
}

