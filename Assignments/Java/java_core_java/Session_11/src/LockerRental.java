
public class LockerRental implements Billable {

    private String rentalName;

    public LockerRental(String rentalName) {
        this.rentalName = rentalName;
    }

    @Override
    public double monthlyCharge() {
        return 300;
    }

    @Override
    public String billLabel() {
        return "Locker Rental: " + rentalName;
    }
}
