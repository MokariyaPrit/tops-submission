
public class StudentMember extends Member {

    private String collegeName;

    public StudentMember(int memberId, String name, String city,
                         double monthlyFee, String collegeName) {

        super(memberId, name, city, monthlyFee * 0.80);
        this.collegeName = collegeName;
    }

    public String getCollegeName() {
        return collegeName;
    }

    @Override
    public double monthlyCharge() {
        return getMonthlyFee();
    }

    @Override
    public String billLabel() {
        return "Student Member: " + getName();
    }

    @Override
    public void showCard() {
        super.showCard();
        System.out.println("Membership Code: " + membershipCode());
        System.out.println("College: " + getCollegeName());
    }
}
