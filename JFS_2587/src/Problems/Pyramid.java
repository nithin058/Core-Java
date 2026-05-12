package Problems;

public class Pyramid {
	/*
	 * QUESTION:
	 * Write a Java program to print a Pyramid Pattern using stars (*).
	 *
	 * Example (n = 5):
	 *
	 *     *
	 *    ***
	 *   *****
	 *  *******
	 * *********
	 */
	public static void main(String[] args) {
		int n=5;
		for(int i=1;i<=n;i++) {
			for(int j=4;j>=i;j--) {
				System.out.print(" ");
				/*
				 * ****
				 * ***-->this in " " space form 
				 * **
				 * *
				 * */
			}
			for(int k=1;k<=i;k++) {
			System.out.print("*");//in same line
		/* *
		 * **
		 * ***
		 * ****
		 * ***** */

			}
			for(int l=2;l<=i;l++) {
				System.out.print("*");//same here but starts with 2 becoz if 2 then only
				//we will avoid extra star from top 
			}
			System.out.println();
		}
	}
}
