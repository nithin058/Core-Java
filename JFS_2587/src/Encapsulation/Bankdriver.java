package Encapsulation;

public class Bankdriver {

	public static void main(String[] args) {//main method and other diff for this
		// TODO Auto-generated method stub
		Bank b= new Bank();
		System.out.println(b.getAcc_num());//getter method to fetch the details
		System.out.println(b.getBalance());
		System.out.println(b.getIfsc());
		System.out.println(b.getName());
	
		//setter method i will update with this
		
		b.setBalance(60000);//updates from 50k to 60k
		System.out.println(b.getBalance());//it gives updates value
	
	}

}
