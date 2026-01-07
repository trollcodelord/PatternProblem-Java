package patternProblem;

public class Pattern27 {
	
	/*
	 
	 
	   E
       D E
       C D E
       B C D E
       A B C D E
	 
	 */

	public static void main(String[] args) {
		
		int row =5;
		
		for(int i=1; i<=row ; i++) {
			
			for(int j=1 ; j<=i ; j++) {
				
				System.out.print((char)(row-i+j-1+65)+" ");
			}
			System.out.println();
		}
	}
}
