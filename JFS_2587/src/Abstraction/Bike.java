package Abstraction;
//child class to inherit abstract class
public class Bike extends Vehicle{
	//The type bike must implement the inherited abstract method Vehicle.start()
	 void start() {//we should override the abstract class
		System.out.println("starts with key");
		//implementation of the abstract method
	}

}
