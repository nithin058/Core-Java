package inheritance;
//3rd class
//extends reservebank which extended bank class

//Multilevel Inheritance
public class Statebank extends Reservebank{
	String s_name="SBI";
	int s_period=24;
	public void loan(int y) {
		System.out.println("loan will be sanctioned in :" + y+"years");
	}
}
