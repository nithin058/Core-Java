package pack1;

public class Bike1 {
	String b_name="tvs";
	double price=90000.00;
	public Bike1() {//Constructor=access_modifier ClassName(){}
		//Non parametrised (as there are no parameters)
		System.out.println("from Constructor 1");
	} 
	//Constructor should be same as ClassName
	public Bike1(String b_name,double price) {//parametrised as we gave parameters in()
		this.b_name=b_name;//this 
		this.price=price;
		System.out.println("from Constructor 2");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bike1 b=new Bike1(); //here Bike1() it internally calls the Constructor (Constructor calling statement -Bike()) 
		//but it calls only one Constructor that is first Constructor -non parametrised constructor
		
		Bike1 b1=new Bike1("tvs",90000.00);//so i created another object to call constructor 2
		//i called parametrised constructor by creating other object
		
		
	}

}
