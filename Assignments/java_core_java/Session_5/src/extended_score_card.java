
public class extended_score_card {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name[]= {"Virat Kohli" , "Rohit Sharma","Hardik Pnadya" ," Shubhman Gill" ,"Vaibhav Suyrvanshi", "Rishbh Pant" };
		int runs[]= {250,200,225,220,195,250};
		
		int total_runs=0;
		int top_run=runs[0];
		String topScorer = name[0];
		int count=0;
		double avg;
		
		System.out.println("-------Ahmedabad Lions---------");
		System.out.println("---Batters Name---");
		 for (int i = 0; i < name.length; i++) {
	            System.out.println("Name: " + name[i] + " | Runs: " + runs[i]);
	        }
	    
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

        System.out.println("Total Runs: " + total_runs);
        System.out.println("Top Scorer: " + topScorer);
        System.out.println("Top Scorer Runs: " + top_run);
        System.out.println("Average Runs: " + avg);
        System.out.println("Batters scored 30 or more: " + count);
		
	}
}
