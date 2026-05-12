package inheritance;

public class TAdriver  {
	
	public static void main(String[]args) {
		Apache a=new Apache("Apache");//this will print both constructors of parent and child
		System.out.println(a.a_mileage);
		System.out.println(a.a_name);
		System.out.println(a.t_mileage);
		System.out.println(a.t_name);
		
	}

}
