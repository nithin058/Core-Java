package inheritance;

public class PEdriver {
//single level inheritance
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e=new Employee();
		System.out.println(e.age);
		System.out.println(e.employeeId);
		System.out.println(e.name);
		System.out.println(e.salary);
		e.profession();
		e.playing();
		
		
	}

}
