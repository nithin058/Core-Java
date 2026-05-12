package pack1;

public class Studt {
	String l="lakshman";
	int age=69;
	String batch="CSE";
	long mob_num=5367256786l;
	
	public void reading() {
		System.out.println("lakshman is reading manga");
	}
	public void playing(String name)//parametrised mathod as we pass the parameters {
	{
		System.out.println("he is playing ludo");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Studt s=new Studt();
		s.reading();
		s.playing("lakshman");//it is parametrised so we should give parameter similar to the datatype given in methodin ()i.e string
		//use of parametrised method
	}

}
