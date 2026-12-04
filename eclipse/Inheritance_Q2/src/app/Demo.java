package app;

import library.PaperBook;
import library.eBook;
import utility.Book;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book [] arr  = new Book[5];
		arr[0] =  new eBook(101,"yayati",500,"adgfiwf",5.0);
		arr[1] =  new PaperBook(201,"hanuman",1000,300,23,04,2005);
		arr[2] =  new eBook(102,"ravan",400,"adgfiwf",5.0);
		arr[3] =  new PaperBook(202,"Seeta",5001,400,23,04,2005);
		arr[4] =  new eBook(103,"ram",1200,"adgfiwf",5.0);

		for(int i = 0;i < arr.length; i++) {
			
			
			System.out.println("price: "+arr[i].calculateCost());
		}
	}

}
