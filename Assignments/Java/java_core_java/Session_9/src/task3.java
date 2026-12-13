class PremiumMember extends Member {

    int lockerNumber;
    String trainerName;

    // Constructor
    PremiumMember(int memberId, String name, String city,
                  double monthlyFee, int lockerNumber, String trainerName) {

        super(memberId, name, city, monthlyFee + 800);

        this.lockerNumber = lockerNumber;
        this.trainerName = trainerName;
    }
}

class VipMember extends PremiumMember {

    boolean hasSteamAccess;

    // Constructor
    VipMember(int memberId, String name, String city,
              double monthlyFee, int lockerNumber,
              String trainerName, boolean hasSteamAccess) {

        super(memberId, name, city, monthlyFee + 400,
              lockerNumber, trainerName);

        this.hasSteamAccess = hasSteamAccess;
    }
}
public class task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Premium Member
		PremiumMember p1 = new PremiumMember(
		        105, "Amit", "Ahmedabad",
		        1500, 201, "Rahul"
		);

		// VIP Member
		VipMember v1 = new VipMember(
		        106, "Karan", "Rajkot",
		        1500, 202, "Amit Trainer", true
		);

		System.out.println("\n--- Premium Member ---");
		p1.showCard();

		System.out.println("Locker Number: " + p1.lockerNumber);
		System.out.println("Trainer Name: " + p1.trainerName);

		System.out.println("\n--- VIP Member ---");
		v1.showCard();

		System.out.println("Locker Number: " + v1.lockerNumber);
		System.out.println("Trainer Name: " + v1.trainerName);
		System.out.println("Steam Access: " + v1.hasSteamAccess);
	}

}
