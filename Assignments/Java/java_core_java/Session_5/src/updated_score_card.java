
public class updated_score_card {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [][] strikersOvers=
				{
						{2,1,4,4,1,0},
						{1,0,2,1,4,6},
						{0,1,2,1,0,1},
						{1,1,1,0,0,6},
						{1,4,1,0,0,2}
				};
		
		int total_innigs=0;
		System.out.println("------- Surat Strikers ---------");
		for(int i=0; i< strikersOvers.length ;i++ )
		{
			int overTotal=0;
			System.out.print("Over " +(i+1) + ":");
			
			for(int j=0;j < strikersOvers[i].length ; j++)
			{
				System.out.print(strikersOvers[i][j] + " ");
				overTotal = overTotal + strikersOvers[i][j];
			}
			System.out.println("|Over Total :" + overTotal);
			total_innigs= total_innigs + overTotal;
		}
			System.out.println("Total Innigs :" + total_innigs);
		}
	}


