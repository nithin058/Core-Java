package StringProblems;
import java.util.Scanner;
public class Replacecharacters {
	 public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String s1=s.replace('a', 'o');//replace(oldchar,newchar) old to new banana--bonono
		System.out.println(s1);
		
		//to replace first letter only
		 String s2=sc.nextLine();
		 String s3=s2.replaceFirst("a","o");//replaceFirst--casesensitive
		 System.out.println(s3);
	 
	 }
}
