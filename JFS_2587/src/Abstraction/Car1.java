package Abstraction;

public class Car1 implements Vehicle1 {//implementing interface
	public void stop() {
		System.out.println("can be stopped with brakes");//implementing abstract method
	}
	
	public void start() {
		System.out.println("can be started with clutch");//implementing abstract method
	}
	//default methods and static methods of Interface either we can use or not use it
	//or either we can OVERRIDE it .(our wish).
	public void fuelType() {
		System.out.println("fuel or electricity");//i overrid the interface method
		//it is not mandatory just for example
	}
	
	public static void main(String[] args) {
		Car1 c1=new Car1();
		c1.fuelType();
		c1.start();
		c1.stop();
		Vehicle1.service();//static so class
	}

}
