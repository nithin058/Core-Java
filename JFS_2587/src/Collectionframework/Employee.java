package Collectionframework;

public class Employee {
	private int id;
	public int getId() {
		return id;
	}
	

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	private String name;
	private double salary;
	
	public Employee(int id,String name,double salary) {
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	
	//if we dont override the toString method
	//it gives object reference as output in the EmployeeTest class
	//so if we override tostring method we convert the obj to string
	public String toString() {//to convert object to the String
		return id + " " + name +" " + salary;//to print String format here print/return id + "" + name + salary;
		//return the datatype we give
	}
	public static void main(String[] args) {
		
	}
	
}
