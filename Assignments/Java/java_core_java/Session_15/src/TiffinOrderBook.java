import java.io.FileWriter;
import java.io.IOException;

public class TiffinOrderBook {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		FileWriter fw=null;
		final String filepath="C:\\Users\\mokar\\OneDrive\\Documents\\Desktop\\darshna\\TOPS\\In Progress Submission\\java_core_java\\Session_15\\src\\tiffin_orders.txt";
		try {
			fw= new FileWriter(filepath);
			fw.write("Asha Patel,Veg Thali,26,3640\n");
            fw.write("Riya Shah,Jain Thali,25,3000\n");
            fw.write("Priya Mehta,Gujarati Thali,30,4500\n");
            fw.write("Amit Patel,Regular Thali,20,2000\n");
            fw.write("Neha Shah,Veg Thali,15,1800\n");
            fw.write("Karan Desai,Special Thali,28,4200\n");

            System.out.println("Tiffin orders saved successfully.");

		}catch(IOException e) {
			System.out.println("Error :" + e.getMessage());
		}finally {
			try {
				if(fw!=null)
				{
					fw.close();
				}
			}catch(Exception e)
			{
				System.out.println("Error While closing file. " + e.getMessage());
			}
		}
	
	}

}
