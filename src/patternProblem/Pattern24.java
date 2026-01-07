package patternProblem;

public class Pattern24 {
	
	/*
	 
	   *        *
       **      **
       * *    * *
       *  *  *  *
       *   **   *
       *   **   *
       *  *  *  *
       * *    * *
       **      **
       *        *
	 
	 */

	public static void main(String[] args) {
		
		int row = 5; 
		int space =8;
		int space_new = 0;
		
		for(int i =1; i<= row; i++)
		{
			
			for(int j =1 ; j<= i ; j++) {
				
				if(j==1 || i==j ) {
					System.out.print("*"+" ");
				}else {
					System.out.print(" "+" ");
				}
			}
			
			for(int k=1 ; k<=space ; k++) {
				
				System.out.print(" "+" ");
			}
			
			for(int t = 1 ; t<=i ; t++) {
				
				if(t==1 || t==i) {
					System.out.print("*"+" ");
				}else {
					System.out.print(" "+" ");
				}
			}
			
			space = space-2;
			System.out.println();
			
		}
		
		
		for(int b = 1; b<=row ; b++) {
			
			for(int f =row;f>=b ; f--) {
				
				if(f==row || b==f) {
					System.out.print("*"+" ");
				}else {
					System.out.print(" "+" ");
				}
			}
			
			for(int z =1; z<=space_new ; z++) {
				System.out.print(" "+" ");
			}
			
			for(int f =row;f>=b ; f--) {
				
				if(f==row || b==f) {
					System.out.print("*"+" ");
				}else {
					System.out.print(" "+" ");
				}
			}
			
			space_new = space_new+2;
			System.out.println();
		}
		
	}
}
