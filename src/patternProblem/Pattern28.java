package patternProblem;

public class Pattern28 {
/*
 
       a
       B c
       D e F
       g H i J
       k L m N o
 
 */
	
	public static void main(String[] args) {
		
		
		int row=5;
		int count =1;
		for(int i=1; i<=row ; i++) {
			
			for(int j=1; j<=i ; j++) {
				
				if(count%2!=0) {
					
					char c = (char) (count-1+65);
					System.out.print(Character.toLowerCase(c)+" ");
				}
				else {
					char v = (char) (count-1+65);
					System.out.print(Character.toUpperCase(v)+" ");
					
				}
				count++;
			}
			System.out.println();
		}
	}
}
