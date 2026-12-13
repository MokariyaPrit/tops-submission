
public class task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Member m1 = new RegularMember(101, "Darshana", "Ahmedabad", 1500);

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
        System.out.println("===== MONTHLY CHARGES =====");

        double total = 0;

        for (Member m : all) {
            System.out.println(m.getName() + ": ₹" + m.monthlyCharge());

            total = total + m.monthlyCharge();
        }

        System.out.println("Total Monthly Charges: ₹" + total);
        }

}
