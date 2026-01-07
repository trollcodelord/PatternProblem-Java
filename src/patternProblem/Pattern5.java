package patternProblem;

public class Pattern5 {
	
	/*
	 
	*
    **
    ***
    ****
    *****
    ****
    ***
    **
    *
	 
	 */

	public static void main(String[] args) {
		
		int n = 5;
		
		for(int i =1; i <=2*n/2 ; i++) {
			
		
				
				for(int j = 1 ; j <=i; j++) {
					
					System.out.print("*"+ " ");
				}
				
				System.out.println();
				
				}
		
		
		for(int k=2*n/2-1; k >=1 ; k--) {
			
			for(int g=1 ;g<=k ; g++) {
				
				System.out.print("*"+ " ");
				
			}
			System.out.println();
		}
			}
			
		}

	


