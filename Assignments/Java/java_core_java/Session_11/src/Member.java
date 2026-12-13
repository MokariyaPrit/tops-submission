
public abstract class Member implements Billable {
    private int memberId;
    private String name;
    private String city;
    private double monthlyFee;

    public Member(int memberId, String name, String city, double monthlyFee) {
        this.memberId = memberId;
        this.name = name;
        this.city = city;
        setMonthlyFee(monthlyFee);
    }

    // Getters
    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setCity(String city) {
        this.city = city;
    }

    // Renewal without coupon
    public double renewalAmount(int months) {
        return monthlyCharge() * months;
    }

    // Renewal with coupon
    public double renewalAmount(int months, String couponCode) {

        double amount = monthlyCharge() * months;

        if (couponCode.equals("GYM10")) {
            amount = amount - (amount * 0.10);
        }

        return amount;
    }

    // Protected method
    protected String membershipCode() {
        return "GYM-" + getMemberId();
    }

    // Default access method (no public/protected/private)
    String branchName() {
        return "Ahmedabad Main Branch";
    }

    public void setMonthlyFee(double monthlyFee) {
        if (monthlyFee < 500 || monthlyFee > 5000) {
            System.out.println("Invalid fee");
        } else {
            this.monthlyFee = monthlyFee;
        }
    }

    public void showCard() {
        System.out.println("Member ID: " + getMemberId());
        System.out.println("Name: " + getName());
        System.out.println("City: " + getCity());
        System.out.println("Monthly Fee: " + getMonthlyFee());
    }
    @Override
    public String billLabel() {
        return "Member: " + getName();
    }

    public abstract double monthlyCharge();
}


