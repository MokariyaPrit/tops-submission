package FestRegistration;

public class Participant {
	String participantId;
    String name;
    String college;
    String event;
    double fee;
    
    public Participant(String participantId, String name,
            String college, String event, double fee) {

        this.participantId = participantId;
        this.name = name;
        this.college = college;
        this.event = event;
        this.fee = fee;
    }
    public void display() {
        System.out.println("Participant ID: " + participantId);
        System.out.println("Name: " + name);
        System.out.println("College: " + college);
        System.out.println("Event: " + event);
        System.out.println("Fee: Rs. " + fee);
        System.out.println("--------------------------");
    }
}
