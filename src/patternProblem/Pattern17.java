package patternProblem;

public class Pattern17 {

	/*
	 
	     1
        212
       32123
      4321234
       32123
        212
         1
	 
	 */
	
	public static void main(String[] args) {
		
		int row = 7;
		int st = 1;
		int sp= row/2;
		
		for(int i=1 ; i<=row ; i++) {
			
			
			for(int s = 1 ; s<=sp ; s++) {
				System.out.print(" ");
			}
		
			int count = st/2+1;
			
			for(int k = 1; k<=st ; k++) {
				
				System.out.print(count);
				
				if(k<=st/2) {
					count--;
					
				}else {
					count++;
				}
			}System.out.println();
			
			if(i<=row/2) {
				
				sp = sp-1;
				st = st+2;
			}else {
				sp = sp+1;
				st= st-2;
			}
		}
	}
}
