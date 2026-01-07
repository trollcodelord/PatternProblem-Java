package patternProblem;

public class Pattern29 {

	/*
	 
	   E D C B A
       D C B A
       C B A
       B As
       A
	 
	 */
	
	public static void main(String[] args) {
		
		
		int row =5;
		
		for(int i=1; i<=row; i++) {
			
			for(int j=i; j<=row ; j++) {
				
				System.out.print(Character.toUpperCase((char)(row-j+65))+" ");
				
			}
			
			System.out.println();
		}
		
	}
}
