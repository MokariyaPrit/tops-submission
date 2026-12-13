
class Member {

    int memberId;
    String name;
    String city;
    double monthlyfee;

    Member(int memberId, String name, String city, double monthlyfee) {
        this.memberId = memberId;
        this.name = name;
        this.city = city;
        this.monthlyfee = monthlyfee;
    }

    void showCard() {
        System.out.println("Member ID: " + memberId +
                ", Name: " + name +
                ", City: " + city +
                ", Monthly Fee: ₹" + monthlyfee);
    }

    double monthlyCharge() {
        return monthlyfee;
    }
 // Renewal amount without coupon
    double renewalAmount(int months) {
        return months * monthlyCharge();
    }

    // Renewal amount with coupon
    double renewalAmount(int months, String couponCode) {

        double amount = months * monthlyCharge();

        if (couponCode.equals("GYM10")) {
            amount = amount - (amount * 0.10);
        }

        return amount;
    }
}

class StudentMember extends Member {

    String collegeName;

    StudentMember(int memberId, String name, String city,
                  double monthlyFee, String collegeName) {
        super(memberId, name, city, monthlyFee * 0.80);
        this.collegeName = collegeName;
    }

    void showCollege() {
        System.out.println("College Name: " + collegeName);
    }
    @Override
    void showCard() {
        super.showCard();
        System.out.println("College Name: " + collegeName);
    }
}

class PremiumMember extends Member {

    int lockerNumber;
    String trainerName;

    PremiumMember(int memberId, String name, String city,
                  double monthlyFee, int lockerNumber, String trainerName) {
        super(memberId, name, city, monthlyFee + 800);
        this.lockerNumber = lockerNumber;
        this.trainerName = trainerName;
    }

    @Override
    double monthlyCharge() {
        return super.monthlyCharge() + 150;
    }@Override
    void showCard() {
        super.showCard();
        System.out.println("Locker Number: " + lockerNumber);
        System.out.println("Trainer Name: " + trainerName);
    }
}

class VipMember extends PremiumMember {

    boolean hasSteamAccess;

    VipMember(int memberId, String name, String city,
              double monthlyFee, int lockerNumber,
              String trainerName, boolean hasSteamAccess) {

        super(memberId, name, city, monthlyFee + 400,
                lockerNumber, trainerName);

        this.hasSteamAccess = hasSteamAccess;
    }

    @Override
    double monthlyCharge() {
        return super.monthlyCharge() + 250;
    }
    @Override
    void showCard() {
        super.showCard();
        System.out.println("Steam Access: " + hasSteamAccess);
    }
}

public class task1 {

    public static void main(String[] args) {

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

     // Store all members in one array
        Member[] all = {m1, s1, s2, p1, p2, v1};

        double totalFees = 0;

        System.out.println("===== GYM MEMBER DETAILS =====");

        for (Member m : all) {

            m.showCard();

            double charge = m.monthlyCharge();

            System.out.println("Monthly Charge: ₹" + charge);

            totalFees = totalFees + charge;

            System.out.println("----------------------------");
        }

        System.out.println("\n===== MONTHLY SUMMARY =====");
        System.out.println("Total Monthly Charges: ₹" + totalFees);
    }
}
