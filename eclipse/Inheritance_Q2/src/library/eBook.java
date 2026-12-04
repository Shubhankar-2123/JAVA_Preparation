package library;

import utility.Book;

public class eBook extends Book {
	String downloadUrl;
	double sizeInMbps;

	public eBook() {
	}

	public eBook(int bookId, String title, float price, String downloadUrl, double sizeInMbps) {
		super(bookId, title, price);
		this.downloadUrl = downloadUrl;
		this.sizeInMbps = sizeInMbps;
	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
		super.display();
		System.out.println("URL : "+ downloadUrl);
		System.out.println("Size (mbps): "+ sizeInMbps);

	}
	public float calculateCost() {
		
		
		if(price <= 500) {
			return price - price * 0.02f;
		}else if(price>500 && price <=1000) {
			return price - price * 0.05f;
		}else if(price>1000 && price <= 5000) {
			return price - price * 0.07f;
		}else {
			return price;
		}
		
	}
	
	
}
