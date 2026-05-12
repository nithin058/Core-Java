package Problems;
/*
 * QUESTION:
 * Write a Java program to print an Inverted Right-Angle Triangle Pattern using stars (*).
 *
 * Example (n = 5):
 *
 * *****
 * ****
 * ***
 * **
 * *
 */
public class InvertedTriangle {
	
	public static void main(String[] args) {
		int n=5;
		for(int i=1;i<=n;i++) {
			for(int j=n;j>=i;j--) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
