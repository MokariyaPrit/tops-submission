
public class TASK4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book[] books = new Book[6];
		
		// Book 1
        books[0] = new Book();
        books[0].bookid = 101;
        books[0].title = "Lost Kingdom";
        books[0].author = "Amit Shah";
        books[0].price = 250;
        books[0].copiesAvailable = 3;

        // Book 2
        books[1] = new Book();
        books[1].bookid = 102;
        books[1].title = "Magic World";
        books[1].author = "Riya Patel";
        books[1].price = 450;
        books[1].copiesAvailable = 2;

        // Book 3
        books[2] = new Book();
        books[2].bookid = 103;
        books[2].title = "Dark Forest";
        books[2].author = "Rahul Mehta";
        books[2].price = 300;
        books[2].copiesAvailable = 5;

        // Book 4
        books[3] = new Book();
        books[3].bookid = 104;
        books[3].title = "Hidden Treasure";
        books[3].author = "Neha Joshi";
        books[3].price = 550;
        books[3].copiesAvailable = 1;

        // Book 5
        books[4] = new Book();
        books[4].bookid = 105;
        books[4].title = "Moonlight Story";
        books[4].author = "Karan Shah";
        books[4].price = 150;
        books[4].copiesAvailable = 4;

        // Book 6
        books[5] = new Book();
        books[5].bookid = 106;
        books[5].title = "Secret Island";
        books[5].author = "Priya Desai";
        books[5].price = 600;
        books[5].copiesAvailable = 2;

        // Display all books
        double totalValue = 0;

        System.out.println("========== LIBRARY SHELF ==========");

        for (int i = 0; i < books.length; i++) {

            System.out.println(
                books[i].bookid + " | " +
                books[i].title + " | " +
                books[i].author + " | ₹" +
                books[i].price + " | " +
                books[i].copiesAvailable
            );

            totalValue = totalValue +
                         (books[i].price * books[i].copiesAvailable);
        }
        
        Member []mem=new Member[2];
        
        //member 1
        mem[0]=new Member();
        mem[0].memberId=1001;
        mem[0].memberName="Meena Trivedi";
        mem[0].city="Ahmedabad";
        mem[0].booksIssued=0;
        
        //member 2
        mem[1] = new Member();
        mem[1].memberId = 202;
        mem[1].memberName = "Aarav Patel";
        mem[1].city = "Rajkot";
        mem[1].booksIssued = 0;

        System.out.println("==============BEFORE BORROWING==============");
        for(int i=0;i<2;i++)
        {
        	  System.out.println("MEMBER:"+ mem[i].memberId +"|"+ mem[i].memberName +"|"+ mem[i].city +"|"+ mem[i].booksIssued);
        }
        int[] memberRequests = {0, 1, 0};
        int[] bookRequests = {3, 3, 2};
        

        System.out.println("\n===== BORROWING REQUESTS =====");

        for (int i = 0; i < 3; i++) {

            int memberIndex = memberRequests[i];
            int bookIndex = bookRequests[i];

            System.out.println("\nRequest " + (i + 1));

            System.out.println("Member: " +
                mem[memberIndex].memberName);

            System.out.println("Book: " +
                books[bookIndex].title);

            if (books[bookIndex].copiesAvailable > 0) {

                books[bookIndex].copiesAvailable--;

                mem[memberIndex].booksIssued++;

                System.out.println("Book issued successfully!");

            } else {

                System.out.println("No copy available");

            }
        }


        // Display final member details
        System.out.println("\n===== MEMBERS AFTER BORROWING =====");

        for (int i = 0; i < mem.length; i++) {

            System.out.println(
                mem[i].memberId + " | " +
                mem[i].memberName + " | " +
                mem[i].city + " | Books Issued: " +
                mem[i].booksIssued
            );
        }


        // Display final book details
        System.out.println("\n===== BOOKS AFTER BORROWING =====");

        for (int i = 0; i < books.length; i++) {

            System.out.println(
                books[i].bookid + " | " +
                books[i].title + " | Copies Available: " +
                books[i].copiesAvailable
            );
        }

	}

}
