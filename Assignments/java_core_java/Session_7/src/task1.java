class Book {

    int bookId;
    String title;
    String author;
    double price;
    int copiesAvailable;
    static String libraryName = "Knowledge Hub Library";
    // Method to issue a book
    boolean issueBook() {

        if (copiesAvailable > 0) {

            copiesAvailable--;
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
    int booksIssued;
    void borrow(Book book) {

     if (book.issueBook()) {

            booksIssued++;
            System.out.println("Issued: " + book.title);

        } else {

            System.out.println("Not available: " + book.title);

        }
    }

}
public class task1 {

    public static void main(String[] args) {

        // Create 8 books
        Book[] books = new Book[8];

        books[0] = new Book();
        books[0].bookId = 101;
        books[0].title = "Lost Kingdom";
        books[0].author = "Aarav Sharma";
        books[0].price = 250;
        books[0].copiesAvailable = 3;

        books[1] = new Book();
        books[1].bookId = 102;
        books[1].title = "Magic World";
        books[1].author = "Riya Patel";
        books[1].price = 450;
        books[1].copiesAvailable = 2;

        books[2] = new Book();
        books[2].bookId = 103;
        books[2].title = "Dark Forest";
        books[2].author = "Rahul Mehta";
        books[2].price = 300;
        books[2].copiesAvailable = 5;

        books[3] = new Book();
        books[3].bookId = 104;
        books[3].title = "Hidden Treasure";
        books[3].author = "Neha Joshi";
        books[3].price = 550;
        books[3].copiesAvailable = 1;

        books[4] = new Book();
        books[4].bookId = 105;
        books[4].title = "Moonlight Story";
        books[4].author = "Karan Shah";
        books[4].price = 150;
        books[4].copiesAvailable = 4;

        books[5] = new Book();
        books[5].bookId = 106;
        books[5].title = "Secret Island";
        books[5].author = "Priya Desai";
        books[5].price = 600;
        books[5].copiesAvailable = 2;

        books[6] = new Book();
        books[6].bookId = 107;
        books[6].title = "The Last Warrior";
        books[6].author = "Arjun Verma";
        books[6].price = 350;
        books[6].copiesAvailable = 3;

        books[7] = new Book();
        books[7].bookId = 108;
        books[7].title = "Dream of Stars";
        books[7].author = "Kavya Trivedi";
        books[7].price = 500;
        books[7].copiesAvailable = 2;


        // Create 2 members
        Member[] members = new Member[2];

        members[0] = new Member();
        members[0].memberId = 201;
        members[0].memberName = "Meena Trivedi";
        members[0].city = "Ahmedabad";
        members[0].booksIssued = 0;

        members[1] = new Member();
        members[1].memberId = 202;
        members[1].memberName = "Aarav Patel";
        members[1].city = "Rajkot";
        members[1].booksIssued = 0;


        // Three borrowing requests
        int[] memberRequests = {0, 1, 0};
        int[] bookRequests = {3, 3, 2};

        System.out.println("===== BORROWING REQUESTS =====");

        for (int i = 0; i < 3; i++) {

            int memberIndex = memberRequests[i];
            int bookIndex = bookRequests[i];

            System.out.println("\nRequest " + (i + 1));

            System.out.println("Member: " +
                    members[memberIndex].memberName);

            System.out.println("Book: " +
                    books[bookIndex].title);

            // Call issueBook() method
            if (books[bookIndex].issueBook()) {

                members[memberIndex].booksIssued++;

                System.out.println("Book issued successfully!");

            } else {

                System.out.println("No copy available");
            }
        }


        // Return one book
        System.out.println("\n===== RETURN BOOK =====");

        books[2].returnBook();
        members[0].booksIssued--;

        System.out.println("Book returned: " +
                books[2].title);


        // Display members
        System.out.println("\n===== MEMBER DETAILS =====");

        for (int i = 0; i < members.length; i++) {

            System.out.println(
                    members[i].memberId + " | " +
                    members[i].memberName + " | " +
                    members[i].city + " | Books Issued: " +
                    members[i].booksIssued
            );
        }


     // Create a Book object for fine calculation
     Book b1 = new Book();

     // Calculate fines
     System.out.println("===== BOOK FINE DETAILS =====");

     System.out.println("0 Days Late  : Rs. " +
             b1.calFine(0));

     System.out.println("5 Days Late  : Rs. " +
             b1.calFine(5));

     System.out.println("7 Days Late  : Rs. " +
             b1.calFine(7));

     System.out.println("12 Days Late : Rs. " +
             b1.calFine(12));

        // Display books
        System.out.println("\n===== BOOK DETAILS =====");

        for (int i = 0; i < books.length; i++) {

            System.out.println(
                    books[i].bookId + " | " +
                    books[i].title + " | Copies Available: " +
                    books[i].copiesAvailable
            );
        }

    }
}


