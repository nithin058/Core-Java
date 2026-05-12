package strings;

import java.lang.reflect.Array;

public class StringMethods {
	public static void main(String[] args) {
		String s=" india is my country ";
		System.out.println(s.length());//21
		System.out.println(s.toUpperCase());//capital letters
		System.out.println(s.toLowerCase());//small letters
		System.out.println(s.trim());//removes spaces
		int vowels=0;
		String s2=s.toLowerCase();
		for(int j=0;j<s2.length();j++) {
			if("aeiou".indexOf(s2.charAt(j))!=-1) {//indexOf(s)
				/*👉 "aeiou".indexOf(s2) means:
“Find the whole string (like india is my country) inside aeiou”
That will always return -1, so your vowels count stays 0.*/
				vowels++;//count vowels
			}
		}
		System.out.println(vowels);
		//reverse string
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			rev=rev+s.charAt(i);//charAt()
		}
		System.out.println(rev);
		//PALINDROME
		if(rev.equalsIgnoreCase(s)) {//equalsIgnoreCase()
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not a Palindrome");
		}
		System.out.println(s.indexOf('c'));//indexOf()
		String substring=s.substring(0, 5);//substring()
		System.out.println(substring);
		
		String[] s3=s.split(" ");
		for(String word:s3) {//split()
		System.out.println(word);
		}
		System.out.println(s.replace(" ", "0"));//replace()
		
		System.out.println(s.contains("india"));
	} 
}
