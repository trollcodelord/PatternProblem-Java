package patternProblem;

public class Pattern19 {

/*
 
  	   *        *
       **      **
       ***    ***
       ****  ****
       **********
       ****  ****
       ***    ***
       **      **
       *        *
 
 
 */
	
	public static void main(String[] args) {
		
		int row =5;
		int space =8;
		int space1 =2;
		
		for(int i=1; i<=row; i++) {
			
			for(int j= 1; j<=i ; j++)
			{
				System.out.print("*"+" ");
			}
			
			for(int k = 1; k<=space ; k++ )
			{
				System.out.print(" "+" ");
			}
			
			for(int m=1; m<=i ; m++) {
				System.out.print("*"+" ");
			}
			
			System.out.println();
			space = space-2;
		}
		
		
		for(int n =1; n<=row ; n++) {
			
			for(int b= row-n; b>=1 ; b--) {
				System.out.print("*"+" ");
			}
			
			for(int v=1; v<=space1 ; v++) {
				System.out.print(" "+" ");
			}
			
			for(int x=row-n; x>=1 ;x--) {
				System.out.print("*"+" ");
			}
			System.out.println();
			space1 = space1+2;
		}
	}
}
