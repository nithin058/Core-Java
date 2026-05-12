package com.cdg.pack1;

public class Parent {
	
	int var=10;
	Parent(){//created constructor
		System.out.println("Parent  constructor");//-->to check whether constructor called or not
		//why refernce variable--bcoz it is refering to object in the heap memory
	}
	
	public void display() {
		System.out.println("Parent Method");
	}

}
