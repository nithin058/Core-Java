package Abstraction;

public class Electriccar implements Electric{
	//implements Electriccar
		//which has 3 methods 1.charge 2.start and stop from vehicle1 interface
	@Override
	public void stop() {
		// TODO Auto-generated method stub
		System.out.println("Electric car stops with a switch");
		
	}

	@Override
	public void start() {
		// TODO Auto-generated method stub
		System.out.println("Electric car starts with a switch");
		
	}

	@Override
	public void charge() {
		// TODO Auto-generated method stub
		System.out.println("Electric car charges");
		
	}

}
