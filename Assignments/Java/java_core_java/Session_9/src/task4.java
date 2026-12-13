
public class task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		        // 1 Plain Member
		        Member m1 = new Member(
		                101, "Darshana", "Ahmedabad", 1500
		        );

		        // 2 Student Members (20% discount)
		        StudentMember s1 = new StudentMember(
		                102, "Riya", "Ahmedabad", 1500, "SVGU"
		        );

		        StudentMember s2 = new StudentMember(
		                103, "Priya", "Rajkot", 1500, "GLS University"
		        );

		        // 2 Premium Members (+ ₹800)
		        PremiumMember p1 = new PremiumMember(
		                104, "Amit", "Surat", 1500, 201, "Rahul"
		        );

		        PremiumMember p2 = new PremiumMember(
		                105, "Neha", "Vadodara", 1500, 202, "Karan"
		        );

		        // 1 VIP Member (+ ₹1200 total)
		        VipMember v1 = new VipMember(
		                106, "Karan", "Ahmedabad",
		                1500, 203, "Amit Trainer", true
		        );

		        // Store all members in one array
		        Member[] all = {m1, s1, s2, p1, p2, v1};

		        double totalFees = 0;
		        double highestFee = 0;
		        String highestMember = "";

		        System.out.println("===== GYM MEMBER DETAILS =====");

		        // Print all member cards
		        for (Member m : all) {

		            m.showCard();

		            totalFees = totalFees + m.monthlyfee;

		            // Find highest paying member
		            if (m.monthlyfee > highestFee) {
		                highestFee = m.monthlyfee;
		                highestMember = m.name;
		            }
		        }

		        // Print total fees
		        System.out.println("\n===== MONTHLY SUMMARY =====");

		        System.out.println("Total Monthly Fees: ₹" + totalFees);

		        System.out.println("Highest Paying Member: " + highestMember);

		        System.out.println("Highest Monthly Fee: ₹" + highestFee);
		    }
		}
