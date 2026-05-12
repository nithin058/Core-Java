package Abstraction;

interface Vehicle1 {
	//public static final int MAX_SPEED=120;(by default it is public static final in interface)
	int MAX_SPEED=120;
	//public-to access anywwhere
	//static-to access with class name--System.out.println(Vehicle.MAX_SPEED);
	//final-to remain constant or To not change value
	
	//abstract class
	public  void stop();//for some vehicles stop can also be diff
	
	//abstract class
	public void start();
	//if i implement only one method then also it shows error /compilation error
	//so we should implement all Abstract methods of interface then only there will be no error
	
	//from java 8 interfaces can also have concrete methods.
	//methods are special which are only default modifier
	
	default void fuelType() {
		System.out.println("vehicles can use electricity or fuel");
	}
	//we can even use static methods according to the java 8
	//Concrete methods can also be in interfaces but those methods should be STATIC or DEFAULT

	static void service() {
		System.out.println("vehicles needs regular service");
	}
}
