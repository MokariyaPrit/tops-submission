
package FestRegistration;

import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;

public class final_festRegistration {

    public static void main(String[] args) {

        List<Participant> participants = new ArrayList<>();

        // Set to check duplicate participant IDs
        HashSet<String> participantIds = new HashSet<>();

        // Set to store unique college names
        HashSet<String> collegeNames = new HashSet<>();

        // 10 registration attempts
        registerParticipant(participants, participantIds,
                new Participant("FEST-101", "Riya Shah", "SVGU Ahmedabad", "Quiz", 200));

        registerParticipant(participants, participantIds,
                new Participant("FEST-102", "Aarav Patel", "GLS Ahmedabad", "Debate", 300));

        registerParticipant(participants, participantIds,
                new Participant("FEST-103", "Meera Joshi", "Pune University", "Dance", 500));

        registerParticipant(participants, participantIds,
                new Participant("FEST-104", "Karan Mehta", "Mumbai University", "Quiz", 150));

        registerParticipant(participants, participantIds,
                new Participant("FEST-105", "Neha Desai", "MSU Vadodara", "Debate", 250));

        registerParticipant(participants, participantIds,
                new Participant("FEST-106", "Dev Shah", "GTU Ahmedabad", "Dance", 400));

        registerParticipant(participants, participantIds,
                new Participant("FEST-107", "Priya Rao", "Delhi University", "Quiz", 100));

        registerParticipant(participants, participantIds,
                new Participant("FEST-108", "Rahul Verma", "Bangalore University", "Dance", 350));

        // Duplicate ID attempts
        registerParticipant(participants, participantIds,
                new Participant("FEST-101", "Jay Patel", "LJ Ahmedabad", "Debate", 200));

        registerParticipant(participants, participantIds,
                new Participant("FEST-104", "Anaya Shah", "Nirma Ahmedabad", "Dance", 400));

        // Final registration list
        System.out.println("\n===== FINAL REGISTRATION LIST =====");
        printParticipants(participants);

        // Calculate college count, total fees and highest fee
        double totalFees = 0;
        Participant highestFeeParticipant = participants.get(0);

        for (Participant p : participants) {

            collegeNames.add(p.college);

            totalFees = totalFees + p.fee;

            if (p.fee > highestFeeParticipant.fee) {
                highestFeeParticipant = p;
            }
        }

        // Final summary
        System.out.println("\n===== FEST REGISTRATION SUMMARY =====");

        System.out.println("Distinct Colleges: " + collegeNames.size());

        System.out.println("Final Registrations: " + participants.size());

        System.out.println("Total Fees Collected: Rs. " + totalFees);

        System.out.println("Highest Fee Participant: "
                + highestFeeParticipant.name);

        System.out.println("Highest Fee: Rs. "
                + highestFeeParticipant.fee);
    }

    // Register participant only if ID is unique
    public static void registerParticipant(
            List<Participant> participants,
            HashSet<String> participantIds,
            Participant p) {

        if (participantIds.add(p.participantId)) {

            participants.add(p);
            System.out.println("Registered: " + p.name);

        } else {

            System.out.println("Duplicate ID: " + p.participantId);
        }
    }

    // Display all participants
    public static void printParticipants(List<Participant> participants) {

        System.out.println("\nTotal Participants: " + participants.size());

        for (Participant p : participants) {
            p.display();
        }
    }
}
