package pack2;

public class Mobile {
	String name="redmi";
	double price=50000;
	long num=6340976545l;
	
	//default Constructor
	public Mobile(){
		System.out.println("from constrctor 1");
	}
	//parametrised
	public Mobile(String name,double price) {
		this.name=name;
		this.price=price;
		System.out.println("from constructor 2");
	}
	public Mobile(long num) {
		this.num=num;
		System.out.println("from constructor 3");
	}
	//if a class has many constructors with same name but diff parameters---Constructor Overloading
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mobile m=new Mobile();
		Mobile m1=new Mobile("Redmi",50000);
		Mobile m2=new Mobile(6340976545l);
		
//class have many  methods with same name but diff parameters------method overloading
	}

}
