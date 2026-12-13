class StudentMember extends Member {

    String collegeName;

    // Constructor
    StudentMember(int memberId, String name, String city,
                  double monthlyFee, String collegeName) {

        super(memberId, name, city, monthlyFee * 0.80);

        this.collegeName = collegeName;
    }

    // Display college details
    void showCollege() {
        System.out.println("College Name: " + collegeName);
    }
}

public class task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Member m1 = new Member(101, "Darshana", "Ahmedabad", 1200);
	        Member m2 = new Member(102, "Priya", "Rajkot", 1500);

	        // Display member cards
	        m1.showCard();
	        m2.showCard();
	        
	        System.out.println("\n--- Student Members ---");

	        // Student Members (Base Fee ₹1500)
	        StudentMember s1 = new StudentMember(
	                103, "Riya", "Ahmedabad", 1500, "SVGU");

	        StudentMember s2 = new StudentMember(
	                104, "Neha", "Rajkot", 1500, "GLS University");

	        // Inherited method
	        s1.showCard();
	        s1.showCollege();

	        System.out.println();

	        s2.showCard();
	        s2.showCollege();
	}

}
