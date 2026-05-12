package sets;

public class AssertionDemo {
	//method without assert
	public int calculateAge(int age) {
		return 2026 - age;
	}
	
	//with Assert
	public int calculateAgeWithAssert(int age) {
		assert age>=0:"age should not be negative";
		return 2026 - age;
	}
	
	public static void main(String[] args) {
		AssertionDemo ad=new AssertionDemo();
		ad.calculateAge(5);
		
		System.out.println(ad.calculateAgeWithAssert(-5));
	}
}
