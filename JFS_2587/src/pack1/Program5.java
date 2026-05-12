package pack1;
import java.util.Scanner;

public class Program5 {

	private static final char[] Positive = null;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//initialization;
		//while(condition){
		// //stmt;
		//updation;
		//}
		//write a program to check whether a number is positive negative or 0
		//Scanner sc=new Scanner(System.in);
//		System.out.println("plz enter the number:");
//		int num=sc.nextInt();
//		if(num>0) {
//			System.out.println("Positive number");	
//		}
//		else if(num<0) {
//			System.out.println("Negative number");
//		}
//		else if(num==0){
//			System.out.println("it is 0");
//		}
//		else {
//			System.out.println("invalid number");
//		}
		//write a program to display the day name based on the day number
		
//		Scanner sc=new Scanner(System.in);
//		System.out.println("plz enter the number:");
//		int day=sc.nextInt();
//		switch(day) {
//		case 1:
//			System.out.println("sunday");
//			break;
//			
//		case 2:
//			System.out.println("monday");
//			break;
//		case 3:
//			System.out.println("tuesday");
//			break;
//		case 4:
//			System.out.println("wednesday");
//			break;
//		case 5:
//			System.out.println("thursday");
//			break;
//		case 6:
//			System.out.println("friday");
//			break;
//		case 7:
//			System.out.println("saturday");
//			break;
//		default:
//			System.out.println("invalid number");
//		}
		
		
		//factors of number
//		Scanner sc=new Scanner(System.in);
//		System.out.println("plz enter the number:");//we give number 6
//		int num=sc.nextInt();
		
//		for(int i=1;i<=num;i++) {//from 1 to increment up to num if num(6)%i(1,2...6)==0 then they are factors
//			if(num%i==0) {
//				System.out.println("factors of" + num "is" + i);
//			}
//		}
//	
		
	//check factorial of given number

//		int f=1;
//		for(int i=1;i<=f;i++) {
//			f=f*i;
//			
//			
//		}
//		System.out.println(f);
//		
//		
		
	// sum of all digits = 566543
		
		
//		Scanner sc=new Scanner(System.in);
//		System.out.println("plz enter the number:");
//		int n=sc.nextInt();
//		int sum=0;// taking sum to store sum initial value will be 0
//		while(n>0) {
//			sum=sum+n%10;//fetching digits(remainder)=num%10
//			n=n/10;//decreasing one by one
//		}
//		System.out.println(sum);
//		
		// product of all digits of a number
		
		Scanner sc=new Scanner(System.in);
		System.out.println("plz enter the number:");
		int n=sc.nextInt();
		int prod=1;
		while(n>0) {
			int rem=n%10;
			prod=prod*rem;
			n=n/10;
			
		}
		System.out.println(prod);
	}
	
	//to reverse the given number
	//rev=rev*10+rem---> fromulae
	
	//Scanner sc=new Scanner(System.in);
	//System.out.println("plz enter the number:");
	//int n=sc.nextInt();
	//int reverse=0;
	//while(n>0){ //as iterations are unknown so i used while
	//int rem=n%10;
	//reverse=reverse*10+rem;//if 478-->0*10+8 next 8*10+7
	//n=n/10;
	//}
	
	
	
}
