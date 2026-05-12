package Encapsulation;

public class Bankaccntdriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bankaccnt b=new Bankaccnt();
		b.setAcc_num("fr356788");
		b.setBalance(5000);
		System.out.println(b.getBalance());
		System.out.println(b.getAcc_num());
		b.deposit(2000);
		System.out.println(b.getBalance());
		b.withdrawal(1000);
		System.out.println(b.getBalance());
	}
}