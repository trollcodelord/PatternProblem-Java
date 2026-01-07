package patternProblem;

public class Pattern12 {
	
	/*
	 
	 
	 * * * * *
      * * * *
       * * *
        * *
         *
         *
        * *
       * * *
      * * * *
     * * * * *
	 
	 
	 
	 
	 */
	
	public static void main(String[] args) {
		
		int row = 5;
		
		for(int i=1; i<=row ; i++) {
			
			
			for(int j = 2; j<=i ; j++) {
				
				System.out.print(" ");
			}
			
			for(int k = row ; k>=i ; k--)
			{
				System.out.print("*"+" ");
			}
			System.out.println();		
		
		}
				
		for(int p=1; p<=row; p++) {
			
			for(int s =row-1 ; s>=p ; s--) {
				System.out.print(" ");
			}
			
			for(int t = 1; t<=p ; t++) {
				System.out.print("*"+" ");
			}
			
			System.out.println();
		}
	}

}
