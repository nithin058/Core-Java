package pack1;

public class Product {
	//create a class product with variables= productid,name,price
		//create method 1.display product 2.calculatetotalprice
	
	String id="AD0067";
	String name="fridge";
	double price=35000;
	
	public void details() {
		System.out.println("product id is " + id);
		System.out.println("name of the product is " + name);
		System.out.println("price of the product is " + price);
		System.out.println("*********************");
	}
	
	public void totalPrice(int n) {
		System.out.println("total products ordered are " + n);
		price*=n;
		System.out.println("total price for the order is " + price);
		System.out.println("*********************");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Product p=new Product();
		p.details();
		p.totalPrice(3);

	}

}
