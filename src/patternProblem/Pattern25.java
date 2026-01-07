package patternProblem;

public class Pattern25 {
	
	/*
	 
	  1 1 1 1 1 1
      2 2 2 2 2
      3 3 3 3
      4 4 4
      5 5
      6
	 
	 */

	public static void main(String[] args) {
		
		int row =6;
		int count =1;
		for(int i=1; i<=row ; i++) {
			
			for(int j = row ; j>= i ; j--) {
				
				System.out.print(count+" ");
			}
			count++;
			System.out.println();
		}
	}
}
