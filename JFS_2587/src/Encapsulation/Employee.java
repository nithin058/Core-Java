package Encapsulation;

public class Employee {
	String name;
	double salary;
	
	public Employee(String name,double salary) {
		this.name=name;
		this.salary=salary;
		System.out.println("from constructor");
	}
	
	public void displayDetails() {
		System.out.println("name of the employee : "+ name);
		System.out.println("salary of employee : "+ salary);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e=new Employee("Nithin",50000); //same method name return type and exact if we execute 
		e.displayDetails();
		//same method diff forms--->POLYMORPHISM
		
		//Method Overriding: if same methodname and same no. of arguements in both class and parents
		//when we access method using child obj after inheritance it will give child method not parent method
		//it means the parent method is overridden by child method.
		
		//Parent    Child
		//Super		Subclass
		//Base		Derived
		//Inheritance--->helps the classes to be organised in hierarchial structure
		//common behaviours and characterstics(common parameters) are defined in higher-level classes(parent class)
		//specialised behaviours(new parameters) are defined in lower-level clases(child classes).
		
		//object class has 8 methods.
		//notify,wait,hashcode,toString--frequently used,<---equals,notifyall,
		//toStringmethod-->
		
		//new-allocates memory for object (in heap area)it has address for that area  ,
		//employee e(e---obj reference) reference variables in stack memory and obj in heap memory
		//this-for variables and this()---for constructor
		//this-current object(name,salary...etc)
		//Object-Instance//obj variables-instance variables
		//Localvariables --variables declared in methods(even for and if loop also is like methods) .they will be used and accesed in method not outside localscope.
		//static initializer block --static{} the code in static will run first. if u want a piece of code to run even before the object is created then we ca use it.
		//{}---->Instance initializer block-->like constructor which we can use to initialise the object. it runs before creating constructor.
		//if variables is declared inside these-----static{} and {} and for() ,if().----then also called as local variables.
		//Local variables cannot be used without giving the values(we have to initialise them).we can declare local variables but to access we should give value.
		//JVM give default values to global variables but for local variables JVM will not give.
		//Final variable- we can't change.//static--to call method or variable without object reference
		//why main method-static----- for JVM=entry point is Main method. so we keep static
		//so that JVM access it directly. without obj . if main method is not static JVM has to create object(so main method is static).
		//final static double PI=3.1467;----we cant change and it is static variable
		//In INTERFACE When we create a variables those are static and final
		//if method is Final then it prevents overriding.
		//Final class--can't be extended or inherited----> prevents INHERITANCE
		
	}

}
