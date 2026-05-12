package pack2;

public class Bike {
//one constructor (strig name,string num)
//other constructor (strig name,string place)  if it is like this it gives error
	//bcoz it takes datatype not variable name nd consider as duplicates  so either u exchange or add other parameter
	
	//Method Overloading*********
	public void Mileage() {//one method non parametrised
		System.out.println("mileage is 40");//
	}
	public void Mileage(int mil) {// same method name but i gave as parametrised
		System.out.println("mileage is " + mil);
	}
	public static void Mileage(String name) {
		System.out.println("name is "+ name);// same method name but i gave static
	}
	public void Mileage(double price) {//same method name but diff parameters
		System.out.println("price is " + price);
	}
	
	//only one block is created for all 3 methods as the name is same for all
	//this helps in code reusability
	//class with many methods but same name and diff parameters is called as Method Overloading
	//Method Overloading & Overriding - Polymorphism
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bike b=new Bike();
		b.Mileage();
		b.Mileage(50);
		b.Mileage(50000.0);
		Mileage("fz");
	}

}
