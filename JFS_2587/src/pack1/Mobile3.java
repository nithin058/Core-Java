package pack1;

public class Mobile3 {
	//create class mobile write down 2 variables and 2 constructor
	String m_name="vivo";
	int ram=8;
	
	//Constructors
	public Mobile3() {
		//NON-parametrised
		System.out.println("from mahesh babu");
	}
	public Mobile3(String m_name,int ram) {
		this.m_name=m_name;
		this.ram=ram;
		System.out.println("from bhAAi");
	}
	//if same it will be duplicate constructor

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mobile3 m=new Mobile3();//to call constructor1
		//create new obj to call other constructor
		Mobile3 m1=new Mobile3("vivo",8);//to call other constructor

	}

}
