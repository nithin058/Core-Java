package StringProblems;

public class Removingdigitsandvowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="123@javaDevLOPer4";
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(!Character.isDigit(ch))//if character is digit is true  if! means is not digit
			{
				result+=ch;
			}
		}
		System.out.println(result);
		
		String result2="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if("AEIOUaeiou".indexOf(ch)==-1) {
				result2+=ch;
			}
		}
		System.out.println(result2);
		
		//or
		String s1=s.replaceAll("[0-9]", "");
		String s2=s.replaceAll("[AEIOUaeiou]", "");
		System.out.println(s1);
		System.out.println(s2);
	}

}
