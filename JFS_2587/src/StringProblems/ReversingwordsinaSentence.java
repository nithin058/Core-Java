package StringProblems;

public class ReversingwordsinaSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="i love java";
		String[] s1=s.split(" ");//split() splits the string--String[] s1=s.split();
		for(int i=s1.length-1;i>=0;i--) {
			System.out.print(s1[i] + " ");//s1[0]=java (converts in array format)
		}
		
		
		
	}

}
