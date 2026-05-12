package Problems;

public class RightTrianglePattern {
	public static void main(String[] args) {
		/*
		 * QUESTION:
		 * Write a Java program to print a Right-Angle Triangle Pattern using stars (*).
		 *
		 * Example (n = 5):
		 *
		 * *
		 * **
		 * ***
		 * ****
		 * *****
		 */
		int n=5;
		
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("*"+ " ");
			}
			System.out.println();
		}
		
	}
}
