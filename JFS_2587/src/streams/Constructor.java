package streams;

public class Constructor {
	String name;
	Constructor(String name){
		this.name=name;
	}
	//a constructor always returns Object(return type:Object)
	
	//if return type and arguments of abstract method of Interface matches with of the Constructor 
	//of other class : then we can use Contsructor Reference
	
    void display() {
		System.out.println(name);
	}
	
	public static void main(String[] args) {
		//lamda expression
		ConstructorRef cr=(name)->new Constructor("nithin");
		Constructor c=cr.getname("nithin");
		c.display();

		//Constructor ref
		// name should be class name(constructor)  and give new after ::
		
		ConstructorRef cr1=Constructor:: new;
		Constructor c1=cr1.getname("pavan");
		c1.display();
		
		
	}

}
