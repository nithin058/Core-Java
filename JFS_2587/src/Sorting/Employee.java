package Sorting;

public class Employee implements Comparable<Employee>{//SYNTAX:class ClassName implements Comparable<ClassName>
	private int id;
	private String name;
	private Double salary;
	
	//create constructor
	public Employee(int id,String name,double salary) {
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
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
	public Double getSalary() {
		return salary;
	}
	public void setSalary(Double salary) {
		this.salary = salary;
	}
	
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "id:"+ id+",name:"+name+",salary:"+salary;
	}
	@Override
	public int compareTo(Employee e) {
		//return Integer.compare(this.id, employee.id);
		
				//return Double.compare(this.salary, employee.salary);
		return this.name.compareTo(e.name);
	}
	
	
	
	

}
