package pack1;

public class Studt2 {
	//4 variables and a 1 method to display them
	
	String name="Lakshman";
	int age=69;
	String branch="CSE";
	long mob_num=6306578657l;
	public void details() {
		System.out.println("my name is"+ name);
		System.out.println("my age is "+ age);
		System.out.println("branch is"+ branch);
		System.out.println("num is "+ mob_num);
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Studt2 s=new Studt2();
		s.details();
		
		

	}

}
