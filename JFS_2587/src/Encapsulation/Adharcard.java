package Encapsulation;

public class Adharcard {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Aadhar a=new Aadhar();
		a.setName("gojo");
		a.setAdhar_num(467058903489l);
		System.out.println(a.getAdhar_num());
		System.out.println(a.getName());
		a.setAdhar_num(369087675430l);
		System.out.println(a.getAdhar_num());
		a.setName("Satoru");
		System.out.println(a.getName());//updation
		

	}

}
