package patternProblem;

public class Pattern23 {
/*
 
           *      *
         *   *  *   *
       *      *      *
 
 */

	public static void main(String[] args) {
		
		int row = 3;
		int star = 1;
		int space =3 ;
		int star_new =1;
		
		for(int i=1; i<=row ; i++) {
			
			for(int j=row-1 ; j>=i ; j--) {
				
				System.out.print(" "+" ");
			}
			
			for(int j=1 ; j<=star ; j++) {
				
				if(j==2 && i ==2 || j==2 && i==3 ||j==3 && i==3 || j==4 && i==3  ) {
					System.out.print(" "+" ");
				}else {
					System.out.print("*"+" ");
				}
			 
			}
			
			for(int h = 1 ; h<=space ; h++) {
				
				System.out.print(" "+" ");
			}
			
			for(int d = 1; d<=star ; d++ ) {
				
				if(d==2 && i ==2 || d==2 && i==3 ||d==3 && i==3 || d==4 && i==3  ) {
					System.out.print(" "+" ");
				}else if(d==1 && i==3 ) {
					
				}else {
					System.out.print("*"+" ");
				}
			}
			
			star = star+2;
			space = space-2;
			star_new = star_new+2;
			
			System.out.println();
		}
		
		
		
	
	}
}
