package Collectionframework;

public class GenericClass <T> {//<T> makes the classs generic class
	T t;//this can be of any datatype
	
	public GenericClass(T t) {
		this.t=t;
	}
	
	//<>----Angular braces
	public void print() {
		System.out.println(t);//now if we pass any datatype it will be printed
		//first i gave string the t becomes string now
		//now 2nd i gave int and it will print int also
	}
	
	public static void main(String[] args) {
		//GenericClass sc=new GenericClass("Codegnan");
		//NOW IF I GAVE INT 2 INSTEAD OF STRING IT TAKES SO WE SAY IT IS NOT TYPE SAFE
		//SO TO AVOID AND TO MAKE SURE OBJ OR CONSTRUCTOR IS TYPESAFE WE SHOULD GIVE THE DATATYPE INSIDE <>. 
		//give it before the ref variable. and also we should give <> after new obj<>();
		GenericClass<String> sc=new GenericClass<>("cdg");
		sc.print();
		
		GenericClass<Integer> ic=new GenericClass<>(300);
		ic.print();
		
		GenericClass<Double> dc=new GenericClass<>(500.0);
		dc.print();
		//this type of constructors are not TYPESAFE---IT TAKES WHATEVER TYPES WE GAVE
		//TYPESAVE: ONLY SHOULD TAKE A CERTAIN TYPE
		
		//TO AVOID THAT U SHOULD GIVE THE TYPE IN THE <>---INSTEAD OF T GIVE DATATYPE
		//THEN IT WILL TAKE ONLY STRING TYPE ONLY
		
	}
	

}
