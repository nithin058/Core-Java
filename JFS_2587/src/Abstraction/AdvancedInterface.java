package Abstraction;
//AN INTERFACE CAN EXTEND ANOTHER INTERFACE
interface AdvancedVehicle extends Vehicle1 {
	//advance vehicle has autopilot so 
	//new abstract method 
	public void autopilot();
	//Advancedinterface extends Vehicle1(which has start and stop abstract methods)

}
