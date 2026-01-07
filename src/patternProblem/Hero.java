package patternProblem;

public class Hero {
	
	public static void main(String[] args) {
		
		int n =5 ;
		//int star = 2*n;
		
		for(int i = 1; i<=n ; i++)
		{
			for (int j = 1; j<=n-i; j++) {
				
				System.out.print(" ");
			}
			
			for(int k = 1 ; k<=i ; k++)
			{
				System.out.print("*"+" ");
				
			}
			
			System.out.println();
			//star = star+2;
		}
	}

}
