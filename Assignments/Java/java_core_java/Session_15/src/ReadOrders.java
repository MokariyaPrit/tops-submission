import java.io.FileReader;
import java.io.IOException;

public class ReadOrders {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FileReader fr=null;
		 int ch;
	     int count = 0;
		final String filepath="C:\\Users\\mokar\\OneDrive\\Documents\\Desktop\\darshna\\TOPS\\In Progress Submission\\java_core_java\\Session_15\\src\\tiffin_orders.txt";
		try {
			fr=new  FileReader(filepath);
			System.out.println("------Tiffin Orders ---------");
			while((ch=fr.read())!=-1) {
				System.out.print((char) ch);
				if(ch=='\n') {
					count++;
				}
			}
			 System.out.println("\nTotal Orders: " + count);
		}catch(IOException e)
		{
			System.out.println("Error: " + e.getMessage());
		}
		finally {
			try {
				if(fr!=null)
				{
					fr.close();
                    System.out.println("File closed successfully.");
				}
			}catch(Exception e)
			{
				System.out.println("Error while closing file." + e.getMessage());
			}
		}
	}

}
