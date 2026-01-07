package patternProblem;

public class Pattern9 {
	
	/*
	 
	*********
     *******
      *****
       ***
        *
	 
	 */

	public static void main(String[] args) {
		
		
		int rows = 5;
		int stars = 2*rows-1;
		
		
		for(int  i =1; i<=rows ; i++) {
			
			for(int j= 2; j<=i ; j++) {
				System.out.print(" ");
			}
			
			for(int k=1; k<=stars; k++) {
				System.out.print("*");
			}
			
			stars = stars-2;
			System.out.println();
		}
		
	}
}
