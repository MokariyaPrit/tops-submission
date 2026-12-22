package ParkingLot;

public class task2{

    public static void main(String[] args) {

        ParkingMeter meter = new ParkingMeter("Bay-1", 20, 1000);

        Thread thread = new Thread(meter);

        // Before starting
        System.out.println("Before start: " + thread.getState());

        // Start thread
        thread.start();

        try {
            // Wait for half a second
            Thread.sleep(500);

            // Check state while running
            System.out.println("After 500ms: " + thread.getState());

            // Wait until thread finishes
            thread.join();

            // Check final state
            System.out.println("After join: " + thread.getState());

        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
    }
}