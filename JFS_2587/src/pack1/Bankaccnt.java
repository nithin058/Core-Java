package pack1;

public class Bankaccnt {
	//create a class by bankaccnt
	//write variables-accntnumber,name,balance
	//create three methods 1.display details 2.deposit,3.withdraw
	
	String acc_num="SBIN100564";
	String name="Nithin";
	double balance=69;
	public void details() {
		System.out.println("your accnt num is " + acc_num);
		System.out.println("your name is " + name);
		System.out.println("Current balance is " + balance);
		System.out.println("********************************");
	}
	public void deposit(double amount) {
		System.out.println("deposited amount is " + amount);
		balance+=amount;//balance+deposited amount (balance is global variable)
		System.out.println("the remaining balance is " + balance );
		System.out.println("********************************");
	}
	public void withdraw(double cash) {
		System.out.println("the cash withdrawed is " + cash);
		double d=balance-cash;
		System.out.println("the remaining balance is " + d);
		System.out.println("********************************");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bankaccnt b=new Bankaccnt();
		b.details();
		b.deposit(34000.0);
		b.withdraw(10000.0);
	}

}
