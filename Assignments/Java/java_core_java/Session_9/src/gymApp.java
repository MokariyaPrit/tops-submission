class Member{
	int memberId;
	String name;
	String city;
	double monthlyfee;
	
	
	Member(int memberId,String name,String city,double monthlyfee){
		this.memberId=memberId;
		this.name=name;
		this.city=city;
		this.monthlyfee=monthlyfee;
	}
    void showCard() {
        System.out.println("Member ID: " + memberId +
                ", Name: " + name +
                ", City: " + city +
                ", Monthly Fee: ₹" + monthlyfee);
    }
}
public class gymApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Member m1 = new Member(101, "Darshana", "Ahmedabad", 1200);
	        Member m2 = new Member(102, "Priya", "Rajkot", 1500);

	        // Display member cards
	        m1.showCard();
	        m2.showCard();
	}

}
