 class Member {

    int memberId;
    String memberName;
    String city;
    int booksIssued;

}
public class task3 {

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

	      Member m1=new Member();
	      m1.memberId=1001;
	      m1.memberName="Meena Trivedi";
	      m1.city="Ahmedabad";
	      m1.booksIssued=0;
	      
	      int maxIndex=0;
	      
	      for(int i=0;i<books.length;i++) {
	    	  if(books[i].copiesAvailable > maxIndex)
	    	  {
	    		  maxIndex=i;
	    	  }
	      }
	      System.out.println();
	      System.out.println("======BEFORE BORROWING==========");
	      System.out.println("MEMBER:"+ m1.memberId +"|"+ m1.memberName +"|"+ m1.city +"|"+ m1.booksIssued);
	      
	      System.out.println("Book:"
	    		  + books[maxIndex].bookid +"|"+  books[maxIndex].title   + "|"+  books[maxIndex].author  +"|"+  books[maxIndex].price +"|"+  books[maxIndex].copiesAvailable     );
	      books[maxIndex].copiesAvailable--;
	      m1.booksIssued++;
	      
	      System.out.println();
	      //display after borrowing
	      System.out.println("=======AFTER BORROWING==========");
	      System.out.println("MEMBER:"+ m1.memberId +"|"+ m1.memberName +"|"+ m1.city +"Books Issued|"+ m1.booksIssued);
	      System.out.println("Book:"
	    		  + books[maxIndex].bookid +"|"+  books[maxIndex].title   + "|"+  books[maxIndex].author  +"|"+  books[maxIndex].price +"|Copies:"+  books[maxIndex].copiesAvailable     );
	      
	      
	      
	}

}
