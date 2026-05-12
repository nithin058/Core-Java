package Abstraction;
//AN INTERFACE CAN EXTEND ANOTHER INTERFACE
interface Electric extends Vehicle1{
	//Electric has charge so 
	//new abstract method 
	public void charge();
	//Electric extends Vehicle1(which has start and stop abstract methods)
}
