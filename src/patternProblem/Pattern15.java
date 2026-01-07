package patternProblem;

public class Pattern15 {

	/*
	 
	 	 *
        * *
       *   *
      *     *
     *       *
      *     *
       *   *
        * *
         *	
	
	 */
	
	public static void main(String[] args) {
		
		int row =5;
		
		for(int i=1; i<=row ; i++)
		{
			
			for(int j = row-i ; j>=1 ; j--) {
				System.out.print(" ");
			}
			
			for(int n = 1; n<=i ; n++) {
		
				if(i == 5 && n ==2 || i == 5 && n ==3 || i == 5 && n ==4 ||  i == 3 && n ==2 || i == 4 && n ==2 || i==4 && n==3)
				{
					System.out.print(" "+" ");
				}
				else
				{
					System.out.print("*"+" ");
				}
				
			}
			
			System.out.println();
		}
		
		
		for(int y= 1; y <=row ; y++)
		{
			
			for(int g = 1 ; g < y ; g++) {
				
				System.out.print(" ");
			}
			
			for(int v = row ; v>=y ; v--) {
				
				if(y == 1 && v ==4 || y==1 && v==3 || y==1 && v ==2 || y==2 && v==4 || y ==2 && v==3 || y ==3 && v==4 )
				{
					System.out.print(" "+" ");
				}
				else
				{
					System.out.print("*"+" ");
				}
			}
			
			System.out.println();
		}
		
	}
}
