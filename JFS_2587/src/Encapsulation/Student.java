package Encapsulation;

public class Student {
//Design class student 
	//private data members;Student Id
	//name//marks
	//provide public getter and setter methods.
	//ensure that marks can not be less than 0 or greater then 100
	
	private String id;
	private String name;
	private double marks;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		//we are assigning the marks here only so u have to give condition here only
		//i gave if else here as we assign in this class only 
		if(0<marks  && marks<100) {// it is not python to give directly so i gave && condition it needs to satisfy both the conditions >0 and <100
			this.marks = marks;//if only b/w 0-100 marks then only prints the marks
			//thats why i gave thismarks here
		}
		else {
			System.out.println("invalid");//id above 100 it gives invalid and prints 0.0
			//i.e invalid and does not print marks if >100 or <0
		}
		
	}
	public static void main(String[]args) {
		
	}
	
	
}
