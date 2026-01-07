package patternProblem;

public class Pattern13 {

	/*
	 
	     *
        * *
       *   *
      *     *
     *********
	 
	 */
	
	
	public static void main(String[] args) {
		
		
		
		int row = 5;
		
		for(int i=1; i<=row ; i++) {
			
			
			for(int j=row-i ; j>=1 ; j--) {
				
				System.out.print(" ");
				
			}
			
			for(int k = 1; k<=i; k++) {
				
				if(k == 2 && i ==3|| k ==3 && i ==4 || k==2 && i == 4)
					System.out.print(" "+" ");
				else
					System.out.print("*"+" ");
			}
			
			System.out.println();
		}
		
	}
}
