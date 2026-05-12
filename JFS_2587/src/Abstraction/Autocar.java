package Abstraction;

public class Autocar implements AdvancedVehicle{
//implements advancedvehicle 
	//which has 3 methods 1.autopilot 2.start and stop from vehicle1 interface
	@Override
	public void stop() {
		// TODO Auto-generated method stub
		System.out.println("stopped using brake");
	}

	@Override
	public void start() {
		// TODO Auto-generated method stub
		System.out.println("started using key");
		
	}

	@Override
	public void autopilot() {
		// TODO Auto-generated method stub
		System.out.println("we use autopilot");
		
	}

}
