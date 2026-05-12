package pack2;

public class Laptop {
//Constructor Chaining*****
	//one Constructor calls another Constructor
	//this is case of one obj can call multiple constructor instead one obj for each constructor
	int id;
	String name;
	double price;
	
	public Laptop() {
		System.out.println("from constructor 1");//default constructor
	}
	public Laptop(int id) {
		this();//calling 1st constructor and no parameters in first
		this.id=id;
		System.out.println("from constructor 2");//created 3 constructors more for constructor chaining
	}
	public Laptop(int id,String name) {
		this(id);//3rd calling 2nd constructor but it is parametrised so give parameters in bracket(id)previous ones
		//removed id as it is already given in this(id)
		this.name=name;//this is new so keep it
		System.out.println("from constructor 3");
	}
	public Laptop(int id,String name,double price) {
		//4th Constructor call 3rd constructor
		this(id,name);//gave parameters of 3rd
		this.price=price;//new parameter
		System.out.println("from constructor 4");
	}
	//calling happens from Bottom to top in constructor chaining
	//4th calls 3rd, 3rd calls 2nd ,2nd calls 1st Constructor ,calling happens by bottom Constructor
	//always Bottom Constructor calls top constructor .top cant call bottom constructor
	//but Execution happens from 1st to last(top to bottom)
	//to call  use this call statement-this(); for parametrised pass parameters and remove the parameters which is already assigned only new parameter should be there
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//now only one obj create and we can call all 4 constructors
		Laptop l=new Laptop(678,"Lenovo", 50000);

	}

}
