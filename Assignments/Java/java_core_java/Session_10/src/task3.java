
public class task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Member m1 = new Member(101, "Darshana", "Ahmedabad", 1500);

        StudentMember s1 = new StudentMember(
                102, "Riya", "Ahmedabad", 1500, "SVGU");

        StudentMember s2 = new StudentMember(
                103, "Priya", "Rajkot", 1500, "GLS University");

        PremiumMember p1 = new PremiumMember(
                104, "Amit", "Surat", 1500, 201, "Rahul");

        PremiumMember p2 = new PremiumMember(
                105, "Neha", "Vadodara", 1500, 202, "Karan");

        VipMember v1 = new VipMember(
                106, "Karan", "Ahmedabad",
                1500, 203, "Amit Trainer", true);

		Member[] all = {m1, s1, s2, p1, p2, v1};
		
		double totalFees = 0;
		double highestFee = 0;
		String highestMember = "";
		
		System.out.println("===== GYM MEMBER DETAILS =====");
		
		for (Member m : all) {
		
		    m.showCard();
		
		    double charge = m.monthlyCharge();
		
		    System.out.println("Monthly Charge: ₹" + charge);
		
		    totalFees += charge;
		
		    if (charge > highestFee) {
		        highestFee = charge;
		        highestMember = m.name;
		    }
		
		    System.out.println("----------------------------");
		}
		
		System.out.println("\n===== MONTHLY SUMMARY =====");
		System.out.println("Total Monthly Charges: ₹" + totalFees);
		System.out.println("Highest Paying Member: " + highestMember);
		System.out.println("Highest Monthly Charge: ₹" + highestFee);

		System.out.println("\n===== MEMBERSHIP RENEWAL =====");

		// Without coupon
		double amount1 = m1.renewalAmount(3);

		System.out.println("3 Months Without Coupon: ₹" + amount1);

		// With coupon
		double amount2 = m1.renewalAmount(3, "GYM10");

		System.out.println("3 Months With GYM10 Coupon: ₹" + amount2);
		
		
	}
}
