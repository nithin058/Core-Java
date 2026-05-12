package StringProblems;
import java.util.Scanner;

public class Countingthewords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.print("enter the string: ");
		Scanner s=new Scanner(System.in);
		String str=s.nextLine();//if only next()--reads one word //nextline()--reads full sentence
		int count=1;//assume string has atleast 1 word
		for(int i=0;i<str.length();i++) {//to check how many words
			if(str.charAt(i)==' ') {//if space comes it means one word is over (==) not(=)
				count++; //so it increases its count
			}
		}
		System.out.println(count);
		

	}

}
