package library;


import utility.Book;
import utility.Date;

public class PaperBook extends Book{
	
	private int numberOfPages;
	private Date dateOfPublication;
	
	
	public PaperBook() {
	}


	public PaperBook(int bookId, String title, float price, int numberOfPages,int d,int m ,int y) {
		super(bookId, title, price);
		this.numberOfPages = numberOfPages;
		this.dateOfPublication = new Date(d,m,y);
	}


	@Override
	public void display() {
		// TODO Auto-generated method stub
		super.display();
		System.out.println("Number of Pages: "+ numberOfPages);
		System.out.println("Date of publication: "+ dateOfPublication);


	}
	
	public float calculateCost() {
		
		
		if(price <= 500) {
			return price - price * 0.02f;
		}else if(price>500 && price <=1000) {
			return price - price * 0.05f;
		}else if(price>1000 && price <= 5000) {
			return price -price * 0.07f;
		}else {
			return price;
		}
		
	}
	
	
	
	
	
}
