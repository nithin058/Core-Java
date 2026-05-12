package pack2;

public class Book {
	//Create a Class with name book with variables
	//bookId,title,author
	//Methods issueBook(),returnBook(),displayStatus().
	
	String Id="3D*2Y";
	String title="One Piece";
	String author="Oda";
	
	public void issueBook(String id,String title, String Issuedate,String author) {
		System.out.println("your id of the book is "+ Id);
		System.out.println("your Issued book is "+ title);
		System.out.println("author of the book is "+ author);
		System.out.println("your Issueddate is " + Issuedate);
		System.out.println("*****************************");
	}
	
	public void returnDate(String returndate) {
		System.out.println("your return date is "+ returndate);
		System.out.println("*****************************");
	}
	public void displayDetails(String Id,String title,String author) {
		System.out.println("Id of the book "+ Id);
		System.out.println("title of the book "+ title);
		System.out.println("author of the book "+ author);
		System.out.println("*****************************");
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book b=new Book();
		b.issueBook("3D*2Y","One Piece","27/1/2026","Oda");
		b.returnDate("5/2/2026");
		b.displayDetails("3D*2Y", "One Piece","Oda");
	}

}
