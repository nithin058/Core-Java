package StringProblems;
import java.util.Scanner;

public class CountingCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Counting characters ee 
		Scanner s=new Scanner(System.in);
		System.out.print("enter the name: ");//tolowercase if u want
		String name=s.next();
		int count=0;
		//to do checking of all chars so for loop
		for(int i=0;i<name.length();i++) {
			if(name.charAt(i)=='e'||name.charAt(i)=='E') {//for char ''.
				count++;
			}
		}
		System.out.println(count);
		
		//counting Vowels in a String
		
		Scanner s1=new Scanner(System.in);
		System.out.print("enter the name: ");//tolowercase if u want
		String name1=s1.next();
		int count1=0;
		//to do checking of all chars so for loop
		System.out.print("vowels :");
		for(int i=0;i<name1.length();i++) {
			if(name1.charAt(i)=='e'||name1.charAt(i)=='i'||name1.charAt(i)=='o'||name1.charAt(i)=='a'||name1.charAt(i)=='u') {//for char ''.
				count1++;
				System.out.print(name1.charAt(i)+ " ");
			}
		}
		System.out.println();
		System.out.println(count1);
		
		


	}
	
}
