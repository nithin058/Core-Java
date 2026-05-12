package Abstraction;
//abstract class
abstract class Vehicle {
	public void stop() {//common behaviour for subclasses--- so CONCRETE METHOD(our wish to override or not)
		System.out.println("vehicle stopped by brakes");
	}
	
	abstract void start();//uncommon behaviour for subclasses---so ABSTRACT METHOD.(implemented in sub class)
	//the abstract method here should be compulsorily overrided in the child class otherwise it shows 
	//compilation error.
	
}
