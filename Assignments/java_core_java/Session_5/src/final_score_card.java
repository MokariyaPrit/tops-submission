
public class final_score_card {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name[]= {"Virat Kohli" , "Rohit Sharma","Hardik Pnadya" ," Shubhman Gill" ,"Vaibhav Suyrvanshi", "Rishbh Pant" };
		int runs[]= {12,10,9,8,5,4};
		
		int total_runs=0;
		int top_run=runs[0];
		String topScorer = name[0];
		int count=0;
		double avg;
		
		System.out.println("-------Ahmedabad Lions---------");
//		System.out.println("---Batters Name---");
//		 for (int i = 0; i < name.length; i++) {
//	            System.out.println("Name: " + name[i] + " | Runs: " + runs[i]);
//	        }
	    
		 for(int r: runs) {
			 total_runs=total_runs+r;
		 }
		 
		 for(int i=0;i<runs.length;i++)
		 {
			 if(runs[i]>top_run)
			 {	 
				 top_run=runs[i];
				 topScorer=name[i];
			 }
			 if(runs[i]>=30)
			 {
				 count++;
			 }
		 }
		 avg=(double) total_runs/runs.length;
		System.out.println("Amedabad Lions Total Runs:" + total_runs);

//        System.out.println("Total Runs: " + total_runs);
//        System.out.println("Top Scorer: " + topScorer);
//        System.out.println("Top Scorer Runs: " + top_run);
//        System.out.println("Average Runs: " + avg);
//        System.out.println("Batters scored 30 or more: " + count);
		
		
		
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
			//System.out.print("Over " +(i+1) + ":");
			
			for(int j=0;j < strikersOvers[i].length ; j++)
			{
				//System.out.print(strikersOvers[i][j] + " ");
				overTotal = overTotal + strikersOvers[i][j];
			}
			//System.out.println("|Over Total :" + overTotal);
			total_innigs= total_innigs + overTotal;
		}
			System.out.println("Total Innigs :" + total_innigs);
			
			if (total_runs > total_innigs) {
			    System.out.println("Ahmedabad Lions won by " + (total_runs - total_innigs) + " runs");
			}
			else if (total_innigs > total_runs) {
			    System.out.println("Surat Strikers won by " + (total_innigs - total_runs) + " runs");
			}
			else {
			    System.out.println("Match tied");
			}
			
//			-------Ahmedabad Lions---------
//			Amedabad Lions Total Runs:1340
//			------- Surat Strikers ---------
//			Total Innigs :48
//			Ahmedabad Lions won by 1292 runs
	
			
//			-------Ahmedabad Lions---------
//			Amedabad Lions Total Runs:61
//			------- Surat Strikers ---------
//			Total Innigs :48
//			Ahmedabad Lions won by 13 runs
			
	
//			-------Ahmedabad Lions---------
//			Amedabad Lions Total Runs:48
//			------- Surat Strikers ---------
//			Total Innigs :48
//			Match tied
			
	
	
	}

}
