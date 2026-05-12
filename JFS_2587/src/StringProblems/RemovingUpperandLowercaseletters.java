package StringProblems;

public class RemovingUpperandLowercaseletters {

	public static void main(String[] args) {
		//UPPERCASE
		String s="JaVa DeveLoPeR";
		String s1=s.replaceAll("[A-Z]","");//regexp--[A-Z]giving multiple
		System.out.println(s1);
		
		//Lowercase
		String s2=s.replaceAll("[a-z]", "");
		System.out.println(s2);
		//both upper and lower
		String s3="123@ABCbcdg";
		String s4=s3.replaceAll("[a-zA-Z]", "");//[a-zA-Z] is upper and lower both
		System.out.println(s4);
		
		//or
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(!Character.isUpperCase(ch))//Character.isUpperCase(ch)-- if character is uppercase(true or false) bcoz it is boolean
			{
				//!Character.isUpperCase(ch)----if ch not uppercase
				result+=ch;
			}
		}
		System.out.println(result);
	}
}
