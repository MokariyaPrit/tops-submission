class Book{
	int bookid;
	String title;
	String author;
	double price;
	int copiesAvailable;
}


public class LibraryDesk {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Book b1= new Book();
		b1.bookid=101;
		b1.title="Java Programming";
		b1.author="James";
		b1.price=350.00;
		b1.copiesAvailable=15;
		
		Book b2= new Book();
		b2.bookid=102;
		b2.title="Python";
		b2.author="Guido";
		b2.price=250.00;
		b2.copiesAvailable=10;
		
		Book b3 = new Book();
        b3.bookid = 103;
        b3.title = "C Programming";
        b3.author = "Dennis Ritchie";
        b3.price = 300.00;
        b3.copiesAvailable = 5;

        System.out.println(b1.bookid + " | " + b1.title + " | " + b1.author + " | " + b1.price + " | " + b1.copiesAvailable);

        System.out.println(b2.bookid + " | " + b2.title + " | " + b2.author + " | " + b2.price + " | " + b2.copiesAvailable);

        System.out.println(b3.bookid + " | " + b3.title + " | " + b3.author + " | " + b3.price + " | " + b3.copiesAvailable);
    }
}

