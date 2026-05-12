package inheritance;
//i extended bank with reserve bank and 
//extended reserve bank using statebank
//now statebank has 2 classes properties (bank and reserve bank)
public class BRSdriver {
//Multilevel Inheritance
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Statebank s=new Statebank();//as statebank extends reserve which extends bank 
		//obj should be created for sbi which can access rbi and bank properties 
		System.out.println(s.b_name);//bank
		System.out.println(s.b_time);
		System.out.println(s.r_name);//rbi
		System.out.println(s.r_period);
		System.out.println(s.s_name);//sbi
		System.out.println(s.s_period);
		s.loan(2);//sbi
		s.roi();//bank
		s.period(32);//rbi
		//extended bank by rbi and rbi by sbi 
		//sbi has both of rbi and bank		
	}

}
