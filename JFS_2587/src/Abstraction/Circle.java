package Abstraction;

public class Circle extends Shape {
	
	//implementation of abstract class
	
	//----If we are not Implementing Abstract method in the Child class. 
	//Then Child class must also be an Abstract class.
	
	void calculateArea() {//we can increase visibility but we should not decrease
		int r = 7;
		double areaofcircle=3.14*r*r;
		System.out.println(areaofcircle);
	}
}
