package StringProblems;
import java.util.Scanner;
public class Distinctletters {
//distinct letters
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String result="";//to store unique values
		for(int i=0;i<s.length();i++) {//to compare letters
			char ch=s.charAt(i);//to check if it is in result. if not we will add it
			//like if apple is there in bag no prob,if not there keep it i bag
			if(result.indexOf(ch)==-1) {//indexof()---if out of bounds it gives-- -1
				//we should use ==(comparison) not =(storing)
				result+=ch;//if b not in result add b if not no problem
			}
		}
		System.out.println(result);
		

	}

}
