package byteStreams;

import java.io.Serializable;

public class Employee implements Serializable {
	int id;
	String name;
	int age;
	transient String password;
	//transient modifier only works with instance variables.
	/*static variables are not serialized at all
	 Serialization works on objects
	 static variables belong to the class, but not individual objects
	 so java does not save static variables when serializing an object. */
	public Employee(int id,String name,int age,String password) {
		this.id=id;
		this.name=name;
		this.age=age;
		this.password=password;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", age=" + age + ", password="+ password+ "]";
	}

	
	
	//implements Serializable
	//when we implement interface we get errors becoz we need to implement the abstract method of interface
	//But When we implement Serializable Interface we dont get error
	//becoz Serializable Interface has no Methods to Override
	//the Interfaces with no Methods called as MARKER INTERFACE.
	//EX: SERIALIZABLE, CLONABLE
	

}
