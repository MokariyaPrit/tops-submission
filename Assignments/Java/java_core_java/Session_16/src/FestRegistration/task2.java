package FestRegistration;

import java.util.List;
import java.util.ArrayList;


public class task2 {
	public static void printParticipants(List<Participant> participants) {

	    System.out.println("Total Participants: " + participants.size());

	    for (Participant p : participants) {
	        p.display();
	    }
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Participant> participants=new ArrayList<>(); 
        participants.add(new Participant("FEST-101", "Riya Shah", "SVGU Ahmedabad", "Quiz", 200));
        participants.add(new Participant("FEST-102", "Aarav Patel", "GLS Ahmedabad", "Debate", 300));
        participants.add(new Participant("FEST-103", "Meera Joshi", "Pune University", "Dance", 500));
        participants.add(new Participant("FEST-104", "Karan Mehta", "Mumbai University", "Quiz", 150));
        participants.add(new Participant("FEST-105", "Neha Desai", "MSU Vadodara", "Debate", 250));
        participants.add(new Participant("FEST-106", "Dev Shah", "GTU Ahmedabad", "Dance", 400));
        participants.add(new Participant("FEST-107", "Priya Rao", "Delhi University", "Quiz", 100));
        participants.add(new Participant("FEST-108", "Rahul Verma", "Bangalore University", "Dance", 350));
        
        System.out.println("Initial Participant:");
        printParticipants(participants);
        participants.add(0, new Participant(
                "FEST-109", "Jay Patel", "LJ University Ahmedabad", "Quiz", 200));

        System.out.println("\nAfter adding walk-in participant:");
        printParticipants(participants);

        // 2. Remove participant by name
        String withdrawName = "Meera Joshi";

        for (int i = 0; i < participants.size(); i++) {

            if (participants.get(i).name.equals(withdrawName)) {
                participants.remove(i);
                break;
            }
        }

        System.out.println("\nAfter participant withdrawal:");
        printParticipants(participants);

        // 3. Correct participant record using set()
        participants.set(2, new Participant(
                "FEST-103", "Meera Joshi", "Pune University", "Debate", 300));

        System.out.println("\nAfter correcting participant record:");
        printParticipants(participants);
    }

}
