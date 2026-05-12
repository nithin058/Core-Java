package pack1;

public class Program3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String nationality="Indian";
		int age=18;
		if(nationality=="Indian")
		{
			if(age>=18)
			{
				System.out.println("You are eligible for voting");
			}
			else {
				System.out.println("Age is not valid");
			}
			
		}
		else
		{
			System.out.println("You are not eligible for voting");
		}

	}

}
