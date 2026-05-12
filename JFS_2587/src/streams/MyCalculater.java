package streams;
//Instance Method Reference(as we are using instance ref).
public class MyCalculater {
	public int Multiply(int a,int b) {
		return a*b;
	}
	//the abstract method in Interface and the method in MyCalculater has same return types
	//and same no. of arguments
	//so we simply use method referencing
	
	public int add(int x,int y) {
		return x+y;
	}
	
	public static int divide(int c,int d) {
		return c/d;
	}
	public static void main(String[] args) {
		
		//Lamda Expression
		Calculator c=(a,b)->a*b;
		System.out.println(c.Operate(10, 20));
		System.out.println("***************************************");
		//the abstract method in Interface and the method in MyCalculater has same return types
		//and same no. of arguments
		//so we simply use method referencing
		MyCalculater mc=new MyCalculater();
		//for method reference: create obj of class 
		//create reference of interface= obj ref :: method of class; no() required
		
		Calculator ca=mc::Multiply;
		System.out.println(ca.Operate(10, 50));
		//::--method references
		//Calculater ca=mc::multiply;
		System.out.println("***************************************");
		Calculator add=mc::add;
		System.out.println(add.Operate(10, 25));
		System.out.println("***************************************");
		//:: --> method reference operator
		//Instance Method Reference(as we are using instance ref).
		
		//there is another reference type:
		//Static Method reference
		//how we perform Static Method reference
		//create reference of interface= classname :: method of class; no() required
		//static--uses classname
		Calculator div=MyCalculater::divide;
		System.out.println(div.Operate(100, 2));
		
	}
}
