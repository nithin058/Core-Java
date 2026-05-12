package pack1;

public class Mobileformethod {
//create class by name mobile write down 4 variables and 2 methods
	//and call the method print the variable
	String company="Vivo";
	int ram=8;
	String color="blue";//variables
	int storage=256;
	
	public void cost() {
		System.out.println("cost is 20k");
	}
	
	public static void waranty() {
		System.out.println("waranty is 2 years");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//creating obj ref and obj
		Mobileformethod m=new Mobileformethod();
		m.cost();
		waranty();
		System.out.println(m.color);
		System.out.println(m.company);
		System.out.println(m.ram);
		System.out.println(m.storage);

	}

}
