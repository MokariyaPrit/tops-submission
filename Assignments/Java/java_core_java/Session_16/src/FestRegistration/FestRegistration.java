package FestRegistration;

import java.util.ArrayList;

public class FestRegistration {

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
        
        
        
        System.out.println("===== FEST REGISTRATION DETAILS =====");

        for (Participant p : participants) {
            p.display();
        }
	}

}
