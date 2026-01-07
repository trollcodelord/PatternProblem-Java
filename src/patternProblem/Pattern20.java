package patternProblem;

public class Pattern20 {

	/*
	 
	   ****
       *  *
       *  *
       *  *
       ****
	 
	 */
	public static void main(String[] args) {
		
		int row = 4;
		
		for(int i=1; i<=row*2+1;  i++) {
			
			for(int j= 1; j<=row ; j++) {
				
				if(i==1  || i==3 && j==1 || i==5 && j ==1 || i==7 && j ==1 || i==9 && j ==1 || i==1 && j==4 || i==3 && j==4 || i==5 && j ==4 || i==7 && j ==4 || i==9 )
				System.out.print("*");
				else
					System.out.print(" ");
			}
			System.out.println();
		}
	}
}
