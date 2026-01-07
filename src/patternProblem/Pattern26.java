package patternProblem;

public class Pattern26 {

	/*
	 
	        1
          2 1 2
        3 2 1 2 3
      4 3 2 1 2 3 4
    5 4 3 2 1 2 3 4 5
	 
	 */
	
	
	public static void main(String[] args) {
		
		int row = 5;
		int star = 1;
		for(int i=1; i<=row ; i++) {
			
			for(int j = row-i ; j>=1 ; j--) {
				System.out.print(" "+" ");
			}
			
			int value = star/2+1;
			
			for(int k= 1; k<=star ; k++) {
				
				System.out.print(value+" ");
				
				if(k<=star/2) {
					value--;
				}else {
					value++;
				}
			}
			star = star +2;
			System.out.println();
			
		}
		
	}
}
