package inheritance;
//2nd class
//it extends bank
//now it will be extended by statebank and statebank can access both classes

//Multilevel Inheritance
public class Reservebank extends Bank {
	String r_name="reserve bank of india";
	int r_period=34;
	
	public void period(int r) {
		System.out.println("period of time is : "+ r);
	}

}
