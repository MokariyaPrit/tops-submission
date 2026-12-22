package ParkingLot;

public class ParkingApp {

    public static void main(String[] args) {

        ParkingMeter meter = new ParkingMeter("Bay-1", 20, 1000);

        Thread t1 = new Thread(meter);

        t1.start();
    }
}