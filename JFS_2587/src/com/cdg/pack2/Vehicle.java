package com.cdg.pack2;

import java.security.DomainCombiner;

public class Vehicle {
	int speed;
	double price;
	double mileage;
	String name;
	Vehicle(){}//if we give parametrised constructor here and we get error in child class 
	//bcoz obj should be created for parametrised 
	//so give default constructor in parent class to avoid error
	
	public Vehicle(int speed,double price,double mileage,String name) {
		this.mileage=mileage;
		this.name=name;
		this.price=price;
		this.speed=speed;
	}
	
	//said to return the vehicle object in method
	//create vehicle object and return the object
	//keep return type=Vehicle (as obj name as return type)
	
	//ex:method with return type(object)
	//public static Student creatStudent(){
	//Student s=new Student(1000,"nithin");---parametrised constructor was there so arguments 
	//return new Student();--->returning obj
	//}
	//in main method--->vehicle vehicle=getvehicle();(static)
	
	//public static Vehicle getvehicle(parameters) {
		//return new vehicle(parameters);--->vehicle obj is created and returned
	//}
	//in main method-->vehicle vehicle=getvehicle();---obj reference
	public Vehicle getVehicleDetails() {
		System.out.println("speed of vehicle is :"+ speed);
		System.out.println("name of vehicle is :" + name);
		System.out.println("mileage is : "+ mileage);
		System.out.println("price of the vehicle is :"+ price);
		return this ;//to return current object we use this.---to call currrent obj--this
		
	}
	
}
