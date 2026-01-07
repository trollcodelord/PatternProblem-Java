package patternProblem;

public class Pattern8 {
/*
 
   		*
       ***
      *****
     *******
    *********
 
 */
	
	public static void main(String[] args) {
		
		int n =5;
		int star = 1;
		
		for(int i=1 ; i<=n ; i++) {
			
			for(int j = n-i; j>=1; j--) {
				
				System.out.print(" ");
				
			}
			for(int k = 0; k <star; k++) {
				
				System.out.print("* ");
				
			}
			star+=2;
			System.out.println();
			
		}
		
	}
}
