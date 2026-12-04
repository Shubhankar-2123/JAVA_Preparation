public class Book {
	private int bookId ;
	private String bookTitle ;
	private float bookPrice;
	
	private static int count ;
	static {
		count = 0;
	}
	public Book(){
		count++;
		bookId = count;
		bookTitle = null;
		bookPrice = 0;
	}
	public Book(String n){
		count ++;
		bookId = count;
		bookTitle = n;
		bookPrice =0;
	}
	public void setPrice(float price){
		bookPrice = price;
	}
	public void display(){	
		System.out.println("Book Id: "+bookId+" , Title = "+bookTitle+", Price : "+bookPrice);
	}
	
		
}