package Encapsulation;
public class Bank {
	private String name="Nithin";//private is keyword and access modifier also
	private long acc_num=4567883689l;
	private double balance=2000;
	private String ifsc="SBIN56784";
	//right click on mouse and select source and do create setter and getter methods (select all)
			//privates and setter and getter method -POJO Class**
			//created for bank class
			//to access the private variables in bank class()
			//use getter method
			//like this
			//getter method -fetching
			//getter and setter -non static
		//if we keep void its wrong as it is String data type 
		//give String in return type
		//non parametrised for getter so no parameters in ()
		//now give setter method for the given getter method
	//setter method is void bcoz it only takes not returns
	//this will be used
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getAcc_num() {
		return acc_num;
	}
	public void setAcc_num(long acc_num) {
		this.acc_num = acc_num;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public String getIfsc() {
		return ifsc;
	}
	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
	}
}
