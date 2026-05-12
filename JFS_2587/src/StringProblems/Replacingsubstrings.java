package StringProblems;

public class Replacingsubstrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="python developer";
		String s1=s.replaceAll("python", "core java");//replaceAll("regexp","what we want to give");
		//replace("python","core java"); also works
		System.out.println(s1);
		
		//remove spaces
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch!=' ') {//if char not equal to empty then only 
				//if empty dont add it
				result+=ch;
			}
		}
		System.out.println(result);
		//or in siimple
		String result1=s.replace(" ", "");//'' it is empty char and it is not allowed
		//i will give ""
		System.out.println(result1);
	}
	
	

}
