
public class PremiumMember extends Member {

    private int lockerNumber;
    private String trainerName;

    public PremiumMember(int memberId, String name, String city,
                         double monthlyFee, int lockerNumber, String trainerName) {

        super(memberId, name, city, monthlyFee + 800);
        this.lockerNumber = lockerNumber;
        this.trainerName = trainerName;
    }

    public int getLockerNumber() {
        return lockerNumber;
    }

    public String getTrainerName() {
        return trainerName;
    }

    @Override
    public double monthlyCharge() {
        return getMonthlyFee() + 150;
    }

    @Override
    public String billLabel() {
        return "Premium Member: " + getName();
    }

    @Override
    public void showCard() {
        super.showCard();
        System.out.println("Membership Code: " + membershipCode());
        System.out.println("Locker Number: " + getLockerNumber());
        System.out.println("Trainer: " + getTrainerName());
    }
}
