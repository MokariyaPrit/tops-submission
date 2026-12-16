
package FestRegistration;

import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;

public class task3 {

    public static void main(String[] args) {

        List<Participant> participants = new ArrayList<>();

        HashSet<String> participantIds = new HashSet<>();

        // Try registering 10 participants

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

        // Duplicate ID
        registerParticipant(participants, participantIds,
                new Participant("FEST-101", "Jay Patel", "LJ Ahmedabad", "Debate", 200));

        // Duplicate ID
        registerParticipant(participants, participantIds,
                new Participant("FEST-104", "Anaya Shah", "Nirma Ahmedabad", "Dance", 400));

        // Display final registration list
        System.out.println("\n===== FINAL REGISTRATION LIST =====");

        printParticipants(participants);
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

    // Display participants
    public static void printParticipants(List<Participant> participants) {

        System.out.println("\nTotal Participants: " + participants.size());

        for (Participant p : participants) {
            p.display();
        }
    }
}
