package pack1;

import java.util.Scanner;

public class Scannerclass {

	public static void main(String[] args) {
		System.out.println("Welcome");
		Scanner sc=new Scanner(System.in);
		System.out.println("your name");
		String name=sc.nextLine();
		System.out.println("Roll no.");
		String no=sc.nextLine();
		System.out.println("date of birth");
		String DOB=sc.nextLine();
		System.out.println("mobile number");
		long mob=sc.nextLong();
		System.out.println("cgpa");
		float cgpa=sc.nextFloat();
		// TODO Auto-generated method stub
		System.out.println("Registartion Succesfull");
		System.out.println("*****User Details are*****");
		System.out.println("Name: "+name);
		System.out.println("No: " +no);
		System.out.println("DOB: " +DOB);
		System.out.println("Mob: " +mob);
		System.out.println("Cgpa: " +cgpa);
	}

}
