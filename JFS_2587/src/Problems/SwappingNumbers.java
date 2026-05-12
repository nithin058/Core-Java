package Problems;

import java.util.Scanner;

public class SwappingNumbers {
	public static void main(String[] args) {
		/*
		 * QUESTION:
		 * Write a Java program to swap two numbers without using a third variable.
		 *
		 * Example:
		 * Input  :
		 * a = 10
		 * b = 20
		 *
		 * Output :
		 * After swapping:
		 * First number = 20
		 * Second number = 10
		 */
		Scanner s=new Scanner(System.in);
		int a =s.nextInt();
		int b=s.nextInt();
		System.out.println("before Swapping:"+a);
		System.out.println("before Swapping:"+b);
		
		//swapping logic first=first+second  next second=first-second, next first=first-second
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("after Swapping:"+a);
		System.out.println("after Swapping:"+b);
	}
}
