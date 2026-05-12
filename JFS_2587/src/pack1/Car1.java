package pack1;

public class Car1 {
	//use of constructor
	//instead of giving many variables for car or any other example
	//if we give one by one example it becomes lengthy 
	//so we should use Constructor
	
	String name;//if we just print them we get default values(none,0.0)
	double price; //i declared parameters or variables
	String color;
	int cc;
	public Car1(String name,double price,String color,int cc) {//parametrised
		this.name=name;//this keyword=will differentiate b/w global and local variable
		//this has the address of the variable which is in use
		this.price=price;
		this.color=color;
		this.cc=cc;
		System.out.println("from constructor");
		System.out.println("***************************");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//obj creation to call constructor
		Car1 c=new Car1("Maruthi",50000.00,"blue",1200);
		//constructor use=assigning value to the variables like name=maruthi..etc
		//create new object
		
		Car1 c1=new Car1("Nano",20000.00,"black",800);
		System.out.println(c.cc);
		System.out.println(c.color);
		System.out.println(c.name);
		System.out.println(c.price);
		System.out.println("************************");
		//to acces other obj c1
		System.out.println(c1.cc);
		System.out.println(c1.color);
		System.out.println(c1.name);
		System.out.println(c1.price);
		
	}

}
