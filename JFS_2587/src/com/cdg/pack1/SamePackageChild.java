package com.cdg.pack1;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class SamePackageChild extends Parent{
	SamePackageChild(){//constructor
		//super()-----this statement will be present even if we give only constructor we will have super by default
		//super()-calls parent class constructor/super class constructor/base class
		//to call with arguement constructor we will give super(values);
		//super() and this() cant be used at a time  
		//and this also should be first and super also should be first only so we cant use both at a time
		System.out.println("SamePackaggeChild");
	}

		
			
		
	public static void main(String[] args) {
		SamePackageChild spc=new SamePackageChild();//by default constructor is called
		System.out.println(spc.var);
		spc.display();
		
		
	}

}
