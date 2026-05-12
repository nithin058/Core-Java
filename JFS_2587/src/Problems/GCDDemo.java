package Problems;

import java.util.Scanner;

public class GCDDemo {

/*
 Question:
 Write a Java program to find the Greatest Common Divisor (GCD) 
 of two numbers using an iterative approach.

 The GCD (Greatest Common Divisor) of two numbers is the largest 
 number that divides both numbers without leaving a remainder.

 Example:
 Input:
 a = 12, b = 18

 Output:
 GCD: 6
*/
	public static void main(String[] args) {
		
		
		Scanner s=new Scanner(System.in);
		int a =s.nextInt();
		int b=s.nextInt();
		
		int gcd=1;
		for(int i=1;i<=a && i<=b;i++) {
			if(a%i==0&&b%i==0) {
				gcd=i;
			}
		}
		System.out.println(gcd);
	}
}
