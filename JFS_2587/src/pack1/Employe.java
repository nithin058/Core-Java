package pack1;

public class Employe {
	byte age = 69;
    short experience = 6;
    static int employeeId = 12045;
    static long phoneNumber = 9876543210L;
    float performanceScore = 4.2f;
    double salary = 72000.50;
    char gender = 'M';
    static boolean isPermanent = true;
    static String employeeName = "Lakshman Rao";
    String department = "phisiotherapist";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(employeeId);
		System.out.println(phoneNumber);
		System.out.println(isPermanent);
		System.out.println(employeeName);
		//obj 
		Employe e=new Employe();
		System.out.println("********");
		
		System.out.println(e.department);
		System.out.println(e.gender);
		System.out.println(e.performanceScore);
		System.out.println(e.salary);
		System.out.println(e.experience);
		

	}

}
