package Assignments;
import java.util.Scanner;
public class FirstNonRepeatingChar {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		String s1=s.nextLine();
		for(int i=0;i<s1.length();i++) {//checks character
			boolean unique=true;
			for(int j=0;j<s1.length();j++) {
				if(i!=j && s1.charAt(i)==s1.charAt(j)) {
					unique=false;
					break;
				}
				
				}
			if(unique) {
				System.out.println(s1.charAt(i));
				return;//stops execution then onwards
			}
			
			
		}
		System.out.println(-1);
		
	}
}
