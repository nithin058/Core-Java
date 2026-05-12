package inheritance;

public class FSDriver {
//Single-Level Inheritance
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Son s=new Son();
		System.out.println(s.f_age);// son class accesing father class also
		System.out.println(s.f_name);
		System.out.println(s.s_age);
		System.out.println(s.s_name);
		
		s.childProdigy();
		s.yellowFlash();//accesed father method also
		
	}

}
