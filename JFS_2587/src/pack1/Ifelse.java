package pack1;
import java.util.Scanner;
public class Ifelse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("pls enter the number....");
		int num=sc.nextInt();
		if(num%2==0) {
			System.out.println("even");
		}
		else {
			System.out.println("odd");
		}
		//more than one condition(3 4 conditions or more) - else if ladder
		if(num==100) {
			System.out.println("grade S");
		}
		else if(num>=90) {
			System.out.println("grade A+");
			
		}
		else if(num>=80) {
			System.out.println("grade A");
		}
		else if(num>=70) {
			System.out.println("grade B");
		}
		else if(num>=60) {
			System.out.println("grade C");
		}
		else if(num>=50) {
			System.out.println("grade D");
		}
		else {
			System.out.println("fail");
		}
		switch(num){
		case 100:
			System.out.println("mahesh babu");
			break;
		case 90:
			System.out.println("thalapathy");
			break;
		case 80:
			System.out.println("yash");
			break;
		case 70:
			System.out.println("tovino thomas");
			break;
		default:
			System.out.println("sampurnesh babu");
			
		}
//nested if example
	}

}
