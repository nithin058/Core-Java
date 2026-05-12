package Abstraction;

abstract class Shape {
	//create an abstract called shape
			//abstract methd--calcarea()
			//normal method--display()---"this is a shape"
			//2 child classes----Circle and Rectangle
			//implement calcarea() in both clases.
			//in main method crate objects of both child classes
	
	public void display() {
		System.out.println("this is a shape");//Concrete method
		//common behaviour
	}
	//Uncommon behaviour
	abstract void calculateArea() ;//abstract method
	//abstract is not accessmodifier here
	//here this method comes under default
	//so in child class i can either use default or public(increasing visibility)
	//but not protected/private(we should not decrease visibility)

}
