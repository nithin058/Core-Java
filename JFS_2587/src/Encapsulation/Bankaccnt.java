package Encapsulation;

public class Bankaccnt {
	//Design a class BankAccnt with:
			//private accnumber
			//private balance
			//Rules:1. Balance cannot be negative
			//Deposit  amount must be positive
			//withdrawal amount should not exceed balance
			//use getter and setter methods to enforce rules
	private String acc_num;
	private double balance;
	public void deposit(int cash) {
		System.out.println("amount to be deposted is :" + cash);
		balance+=cash;
	}
	public void withdrawal(int money) {
		if(money<balance) {
			balance-=money;
			System.out.println("amount to be withdrawed is : "+ money);
		}
		else {
			System.out.println("insufficient funds");
		}
	}
	public String getAcc_num() {
		return acc_num;
	}
	public void setAcc_num(String acc_num) {
		this.acc_num = acc_num;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	
}
