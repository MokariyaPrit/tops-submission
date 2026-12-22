package ParkingLot;

import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

public class task4 {

    public static void main(String[] args) {

        // Create ArrayList for meters
        ArrayList<ParkingMeter> meters = new ArrayList<>();

        // Create ArrayList for threads
        ArrayList<Thread> threads = new ArrayList<>();

        // Add three parking meters
        meters.add(new ParkingMeter("Bay-1", 10, 1000));
        meters.add(new ParkingMeter("Bay-2", 15, 1500));
        meters.add(new ParkingMeter("Bay-3", 20, 2000));

        // Create threads
        for (ParkingMeter meter : meters) {

            Thread t = new Thread(meter);

            threads.add(t);
        }

        // Start all threads
        for (Thread t : threads) {
            t.start();
        }

        // Wait for all threads to finish
        for (Thread t : threads) {

            try {
                t.join();

            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
                return;
            }
        }

        // Calculate total fee
        double total = 0;

        try {

            FileWriter fw = new FileWriter("parking_summary.txt");

            for (ParkingMeter meter : meters) {

                fw.write(meter.bayName + " fee: ₹" + meter.getFee() + "\n");

                total = total + meter.getFee();
            }

            fw.write("Total collected: ₹" + total);

            fw.close();

            System.out.println("Parking summary created successfully!");

        } catch (IOException e) {

            System.out.println("File writing error: " + e.getMessage());
        }
    }
}