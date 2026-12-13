
public class task4 {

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
	
		System.out.println("\n===== MEMBERSHIP RENEWAL =====");

		// Without coupon
		double amount1 = m1.renewalAmount(3);

		System.out.println("3 Months Without Coupon: ₹" + amount1);

		// With coupon
		double amount2 = m1.renewalAmount(3, "GYM10");

		System.out.println("3 Months With GYM10 Coupon: ₹" + amount2);
		
		System.out.println("\n===== 3 MONTHS RENEWAL DETAILS =====");

		for (Member m : all) {

		    System.out.println("\nMember Name: " + m.name);

		    double normal = m.renewalAmount(3);
		    double discount = m.renewalAmount(3, "GYM10");
		    double wrongCoupon = m.renewalAmount(3, "gym10");

		    System.out.println("Without Coupon: ₹" + normal);
		    System.out.println("With GYM10: ₹" + discount);
		    System.out.println("With gym10: ₹" + wrongCoupon);


		//	===== MEMBERSHIP RENEWAL =====
		//	3 Months Without Coupon: ₹4500.0
		//	3 Months With GYM10 Coupon: ₹4050.0
		//	
		//	===== 3 MONTHS RENEWAL DETAILS =====
		//	
		//	Member Name: Darshana
		//	Without Coupon: ₹4500.0
		//	With GYM10: ₹4050.0
		//	With gym10: ₹4500.0
		//	
		//	Member Name: Riya
		//	Without Coupon: ₹3600.0
		//	With GYM10: ₹3240.0
		//	With gym10: ₹3600.0
		//	
		//	Member Name: Priya
		//	Without Coupon: ₹3600.0
		//	With GYM10: ₹3240.0
		//	With gym10: ₹3600.0
		//	
		//	Member Name: Amit
		//	Without Coupon: ₹7350.0
		//	With GYM10: ₹6615.0
		//	With gym10: ₹7350.0
		//	
		//	Member Name: Neha
		//	Without Coupon: ₹7350.0
		//	With GYM10: ₹6615.0
		//	With gym10: ₹7350.0
		//	
		//	Member Name: Karan
		//	Without Coupon: ₹9300.0
		//	With GYM10: ₹8370.0
		//	With gym10: ₹9300.0
		}
	}

}
