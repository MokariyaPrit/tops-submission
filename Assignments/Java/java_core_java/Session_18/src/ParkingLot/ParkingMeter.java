package ParkingLot;

public class ParkingMeter implements Runnable {

    String bayName;
    double ratePerTick;
    int delayMillis;
    double fee = 0;

    public ParkingMeter(String bayName, double ratePerTick, int delayMillis) {
        this.bayName = bayName;
        this.ratePerTick = ratePerTick;
        this.delayMillis = delayMillis;
    }

    @Override
    public void run() {

        for (int i = 0; i < 5; i++) {

            try {
                Thread.sleep(delayMillis);

                fee = fee + ratePerTick;

                System.out.println(bayName + " fee: ₹" + fee);

            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
                break;
            }
        }
    }

    // Getter method
    public double getFee() {
        return fee;
    }
}