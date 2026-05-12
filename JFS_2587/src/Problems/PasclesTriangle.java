package Problems;


/*
 * QUESTION:
 * Write a Java program to print Pascal’s Triangle.
 *
 * Pascal’s Triangle is a triangular array where each number is the sum of the two numbers above it.
 *
 * Example (n = 4):
 *
 * 1
 * 1 1
 * 1 2 1
 * 1 3 3 1
 */
public class PasclesTriangle {
	public static void main(String[] args) {
		int n=4;
		
		for(int i=0;i<4;i++) {
			int num=1;//first element always 1
			for(int j=0;j<=i;j++) {
				System.out.print(num+ " ");
				
				num=num*(i-j)/(j+1);
			}
			System.out.println();
		}
	}
}
