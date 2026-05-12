package StringProblems;
import java.util.Scanner;

public class Reverseastring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("enter the string: ");
		String c=s.next();
		String rev="";
		for(int i=c.length()-1;i>=0;i--) {
			rev=rev + c.charAt(i);
		}
		System.out.println(rev);
		if(rev.equals(c)) {//for String we should use equals()
			System.out.println("Palindrome");
		}
		else {
			System.out.println("lux papa is pichipook");
		}
		
	}

}
