import java.io.FileWriter;
import java.io.IOException;

public class AddOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FileWriter fw=null;
		final String filepath="C:\\Users\\mokar\\OneDrive\\Documents\\Desktop\\darshna\\TOPS\\In Progress Submission\\java_core_java\\Session_15\\src\\tiffin_orders.txt";
		try {
			fw=new FileWriter(filepath ,true);
			fw.write("Pooja Mehta,Special Thali,25,3750\n");

	            System.out.println("New order added successfully.");

		}catch(IOException e) {
			System.out.println("Error." + e.getMessage());
		}finally {
			try {
				if(fw!=null)
				{
					fw.close();
                    System.out.println("File closed successfully.");
				}
			}catch(Exception e)
			{
				System.out.println("Error while closing file." + e.getMessage());
			}
		}
	}

}
