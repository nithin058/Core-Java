package pack1;

public class Student1 {
	int id=202;//datatype variable_name=value;
	static String name="Nithin";
	String branch="cse";
	long mob_num=6666378834l;
	double salary=5000.0;
	double marks=79.5;
	static String c_name="IARE";
	char grade='A';

	public static void main(String[] args) {
		
		double a=10.00;
		int b=2;
		int c=(int)a/b;
		System.out.println(c);

		
		System.out.println(name);
		System.out.println(c_name);
		//object creation
		//ClassName obj_ref=new Classname();
		Student1 s =new Student1();
		System.out.println(s.id);
		System.out.println(s.branch);
		System.out.println(s.mob_num);
		System.out.println(s.salary);
		System.out.println(s.marks);
		System.out.println(s.grade);
		
		
		
		
		
		
		// TODO Auto-generated method stub

	}

}
