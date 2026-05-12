package inheritance;
//child class
public class Apache extends Tvs{
	int a_mileage=38;
	String a_name="Apache";
	public Apache(String a_name) {//constructor chaining
		super();//helps in calling parent class constructor --super() 
		this.a_name=a_name;
		System.out.println("from apache constructor");
	}
}
