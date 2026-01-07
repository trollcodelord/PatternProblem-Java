package patternProblem;

public class Pattern16 {
	
	/* Pascal Triangle 
	 
	 		  1
            1   1
          1   2   1
        1   3   3   1
      1   4   6   4   1
	 
	 */

	
	public static void main(String[] args) {
		
		
		int row = 5;
		
		for(int i = 1; i<=row ; i++) {
			
			int C = 1;
			
			
			for(int s = row-i ; s>=1 ; s-- ) {
				System.out.print(" ");
			}
			
			for(int j = 1 ; j<=i ; j++) {
				
				System.out.print(C+" ");
				
				C = C*(i-j)/j;
			}
			
			System.out.println();
		}
	}
}
