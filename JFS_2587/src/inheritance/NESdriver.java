package inheritance;

public class NESdriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SMSNotification s=new SMSNotification();
		System.out.println(s.otp);
		System.out.println(s.s_msg);
		System.out.println(s.type);
		System.out.println(s.type_2);
		System.out.println(s.type_1);
		System.out.println("***************************************************");
		
		EmailNotification e=new EmailNotification();
		System.out.println(e.e_code);
		System.out.println(e.e_notify);
		System.out.println(e.type);
		System.out.println(e.type_1);
		System.out.println(e.type_2);
	}

}
