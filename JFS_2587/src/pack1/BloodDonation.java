package pack1;

public class BloodDonation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age=20;
		double weight=50.56;
		if(age>=18)
		{
			if(weight>=45)
			{
				System.out.println("You are eligible for blood donation");
			}
			else {
				System.out.println("weight is not valid");
			}
			
		}
		else {
			System.out.println("You are not eligible for blood donation");
		}

	}

}
