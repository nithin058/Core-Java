package Encapsulation;

public class Studentdriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s=new Student();
		s.setId("ac8");
		s.setName("Nithin");
		s.setMarks(89);
		System.out.println(s.getId());
		System.out.println(s.getMarks());
		System.out.println(s.getName());
	}

}
