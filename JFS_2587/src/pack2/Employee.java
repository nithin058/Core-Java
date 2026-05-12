package pack2;

public class Employee {
	//Create a class named Employee
	//the class should have 3 constructors
	//default and 2 Constructors with parameters
	//Display the employee details at the end
	int id;
	String name;
	
	public Employee() {
		System.out.println("from constructor 1");//default
	}
	public Employee(int id) {
		this();//calling const 1
		this.id=id;//parameter
		System.out.println("from constructor 2");
		}
	public Employee(int id,String name) {
		this(id);//const 3 calling const 2 and called const 2 parameter
		this.name=name;//new parameter
		System.out.println("from constructor 3");
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e=new Employee(467,"Nithin");
		System.out.println("*********************************");
		System.out.println("Details of the Employee:");
		System.out.println(e.id);
		System.out.println(e.name);
	}
	//output will be top to bottom 1-4 

}
