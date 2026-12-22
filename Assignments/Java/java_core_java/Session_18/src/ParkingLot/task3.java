package ParkingLot;

public class task3 {

    public static void main(String[] args) {

        // Create three parking meters
        ParkingMeter meter1 = new ParkingMeter("Bay-1", 10, 1000);

        ParkingMeter meter2 = new ParkingMeter("Bay-2", 15, 1500);

        ParkingMeter meter3 = new ParkingMeter("Bay-3", 20, 2000);

        // Create three separate threads
        Thread t1 = new Thread(meter1);
        Thread t2 = new Thread(meter2);
        Thread t3 = new Thread(meter3);

        // Start all threads
        t1.start();
        t2.start();
        t3.start();

    }
}