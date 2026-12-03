
public class task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book[] books = new Book[6];

        // Parameterized constructors
        books[0] = new Book(101, "Lost Kingdom", "Aarav Sharma", 250, 3);

        books[1] = new Book(102, "Magic World", "Riya Patel", 450, 2);

        books[2] = new Book(103, "Dark Forest", "Rahul Mehta", 300, 5);

        books[3] = new Book(104, "Hidden Treasure", "Neha Joshi", 550, 1);

        books[4] = new Book(105, "Moonlight Story", "Karan Shah", 150, 4);

        // Default constructor
        books[5] = new Book();

     // Create second edition using copy constructor
     Book secondEdition = new Book(books[0]);

     // Change only copied object's title and price
     secondEdition.title = secondEdition.title + " - 2nd Edition";

     secondEdition.price = secondEdition.price + 50;

     // Display original book
     System.out.println("===== ORIGINAL BOOK =====");

     System.out.println("Title: " + books[0].title);
     System.out.println("Price: " + books[0].price);

     // Display copied book
     System.out.println("\n===== SECOND EDITION =====");

     System.out.println("Title: " + secondEdition.title);
     System.out.println("Price: " + secondEdition.price);
     System.out.println();
        // Display all books
        for (int i = 0; i < books.length; i++) {

            System.out.println("Book ID: " + books[i].bookId);
            System.out.println("Title: " + books[i].title);
            System.out.println("Author: " + books[i].author);
            System.out.println("Price: " + books[i].price);
            System.out.println("Copies: " + books[i].copiesAvailable);

            System.out.println("----------------------");
        }
		

	Book b1 = books[0];
	
	System.out.println("===== ISSUE BOOK TEST =====");
	
	// Issue one copy
	System.out.println("Issue one: " + b1.issueBook());
	
	// Issue two copies
	System.out.println("Issue two: " + b1.issueBook(2));
	
	// Request more copies than available
	System.out.println("Issue five: " + b1.issueBook(5));
	
	System.out.println("Remaining Copies: " + b1.copiesAvailable);
		
	System.out.println();

		System.out.println("===== MEMBER DETAILS =====");
		
		// First constructor
		Member m1 = new Member("Meena Trivedi");
		
		// Second constructor
		Member m2 = new Member("Aarav Patel", "Rajkot");
		
		// First constructor
		Member m3 = new Member("Riya Shah");
		
		// Second constructor
		Member m4 = new Member("Rahul Mehta", "Ahmedabad");
		
		// Display members
		Member[] members = {m1, m2, m3, m4};
		
		for (int i = 0; i < members.length; i++) {
		
		    System.out.println("ID: " + members[i].memberId);
		    System.out.println("Name: " + members[i].memberName);
		    System.out.println("City: " + members[i].city);
		
		    System.out.println("----------------");
		}


	}

}
