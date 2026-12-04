package utility;

public abstract class Book {
	
	private int bookId;
	private String title;
	protected float price;
	public Book() {
	}
	public Book(int bookId, String title, float price) {
		this.bookId = bookId;
		this.title = title;
		this.price = price;
	}
	
	public void display() {
		
		System.out.println("Book ID : "+ bookId);
		System.out.println("Title : "+ title);
		System.out.println("Price : "+ price);

	}
	
	public abstract float calculateCost();
}
