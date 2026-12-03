class Book {

    int bookId;
    String title;
    String author;
    double price;
    int copiesAvailable;
    static String libraryName = "Knowledge Hub Library";

    Book() {
        title = "Untitled";
        author = "Unknown";
        price = 0;
        copiesAvailable = 1;
    }

    // Parameterized Constructor
    Book(int bookId, String title, String author,
         double price, int copiesAvailable) {

        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        this.copiesAvailable = copiesAvailable;
    }

 // Copy Constructor
    Book(Book other) {
    	this.bookId = other.bookId;
    	this.title = other.title;
    	this.author = other.author;
    	this.price = other.price;
    	this.copiesAvailable = other.copiesAvailable;
    }


	boolean issueBook() {
	    return issueBook(1);
	}
	
	boolean issueBook(int copies) {
	
	    if (copies > 0 && copiesAvailable >= copies) {
	        copiesAvailable = copiesAvailable - copies;
	        return true;
	    } else {
	        return false;
	    }
}


    // Method to return a book
    void returnBook() {

        copiesAvailable++;

    }
    //calculate fine
    double calFine (int dayslate)
    {
    	
    	if(dayslate<=0)
    	{
    		return 0;
    	}
    	else if(dayslate<=7) {
    		return dayslate*2;
    	}
    	else {
    		return (7*2) +((dayslate-7)*5);
    	}
    }
    static int totalCopies(Book[] shelf) {

        int total = 0;

        for (int i = 0; i < shelf.length; i++) {

            total = total + shelf[i].copiesAvailable;
        }

        return total;
       }
}


class Member {

    int memberId;
    String memberName;
    String city;

    static int nextId = 1001;

    // Constructor 1
    Member(String memberName) {
        this(memberName, "Not given");
    }

    // Constructor 2
    Member(String memberName, String city) {

        this.memberId = nextId++;
        this.memberName = memberName;
        this.city = city;
    }
}

public class task1 {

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

	    
	        // Display all books
	        for (int i = 0; i < books.length; i++) {

	            System.out.println("Book ID: " + books[i].bookId);
	            System.out.println("Title: " + books[i].title);
	            System.out.println("Author: " + books[i].author);
	            System.out.println("Price: " + books[i].price);
	            System.out.println("Copies: " + books[i].copiesAvailable);

	            System.out.println("----------------------");
	        }
	}
}
