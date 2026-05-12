package Abstraction;

public class Interfacedemo {

	
	public static void main(String[] args) {
		Bus1 b=new Bus1();
		b.start();
		b.stop();
		System.out.println("******************************");
		Car1 c=new Car1();
		c.start();
		c.stop();
		System.out.println("******************************");
		Bike1 b1=new Bike1();
		b1.start();
		b1.stop();
		System.out.println("******************************");
	}
}
