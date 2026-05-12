package java8enhancements;
//till java 7 interfaces have only abstract methods 
//from 8 default and static methods also there
public interface MyIface {
	//an Interface can have any no. of abstract methods
	//But if it has 1 abstract method in a Interface---Functional Interface
	
	//void myMethod(){}----not default modifier
	//it is no modifier
	
	//real default modifier---default void method(){}--this is correct default modifier
	//these type of methods are allowed from java
	
	public void face();
}
