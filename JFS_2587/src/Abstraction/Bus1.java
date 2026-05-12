package Abstraction;

public class Bus1 implements Vehicle1 {

	public void start() {
		System.out.println("can be started with gearrod");//implementing abstract method
	}
	public void stop() {
		System.out.println("can be stopped using clutch and brake");//implementing abstract method
	}
}
