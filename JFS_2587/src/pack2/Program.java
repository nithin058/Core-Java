package pack2;

public class Program {
	int id;
	String name;
	//Constructor overloading and method overloading
	
	//Constructors with same names and diff parameters
	public Program() {
		System.out.println("Constructor 1");
		System.out.println("*****************");
	}
	public Program(int id) {
		this.id=id;
		System.out.println("constructor 2");
		System.out.println("*****************");
	}
	public Program(int id,String name) {
		this.id=id;
		this.name=name;
		System.out.println("constructor 3");
		System.out.println("*****************");
	}
	
	public void reading(int id) {
		System.out.println("id is :" + id);
		System.out.println("*****************");
	}
	public static void reading(String name) {
		System.out.println("name is "+ name);
		System.out.println("*****************");
	}
	public void reading(int id,String name) {
		System.out.println("id : "+ id);
		System.out.println("name : " + name);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Program p=new Program();
		Program p1=new Program(46);
		Program p2=new Program(46,"Nano");
		p.reading(46);
		reading("Nano");//static can be done by class but obj also it will come
		// this is static but it came with object also like this:-p.reading("Nano");it will also work like this
		p.reading(46, "Nano");
	}

}
