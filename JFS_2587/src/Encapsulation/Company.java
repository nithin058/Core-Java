package Encapsulation;

public class Company {
	//create a class company where:
		//company name is private and initialised using constructor.
		//only a getter method is provided
		//no setter method is allowed.
		//write program to demonstrate encapsulation
	private String name;
	public Company(String name) {
		this.name=name;
		System.out.println("from constructor 1");
	}
	public String getName() {
		return name;
	}

}
