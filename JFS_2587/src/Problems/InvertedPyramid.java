package Problems;
/*
 * QUESTION:
 * Write a Java program to print an Inverted Pyramid Pattern using stars (*).
 *
 * Example (n = 5):
 *
 * *********
 *  *******
 *   *****
 *    ***
 *     *
 */
public class InvertedPyramid {
 public static void main(String[] args) {
	 int n=5;
	for(int i=1;i<=n;i++) {
		for(int j=2;j<=i;j++) {//doest not print " " first time as we need ******** in first row with out " "
			System.out.print(" ");
		}
		for(int k=n;k>=i;k--) {
			System.out.print("*");
		}
		for(int l=n-1;l>=i;l--) {
			System.out.print("*");
		}
		System.out.println();
	}
}
}
