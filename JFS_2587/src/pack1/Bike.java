package pack1;

public class Bike {
	String name="Apache";//parameter is datatype+variable
	double price=50000;
	String color="red";
	String bike_num="AP5687";// 4 parameters
	
	//method creation
	//acces_modifier return_type(void ie no return) methodname()(lowercamel letters)
	public void speed()//parametrised method means we passed parameter in ()
	//inside()if there is nothing it is called non parametrised method
	{//add static after access modifier it becomes static method
		System.out.println("speed is 120km/h");
	}
	public static void milage() {
		System.out.println("milage is 40km/hr");
	}
	public static void main(String[] args) {//main method//->method declaration
		// TODO Auto-generated method stub
		//static method by methodname;non static called by obj ref
		//method body
		Bike b=new Bike();
		b.speed();//calling non static method by obj ref
		milage();//called static method by methodname(method();)
		System.out.println(b.bike_num);
		System.out.println(b.color);
		System.out.println(b.name);//calling non static variables by obj ref
		System.out.println(b.price);
	}

}
