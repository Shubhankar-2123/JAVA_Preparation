package app;

import category.BikeRide;
import category.CarRide;
import utility.Ride;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Ride r1 = new Ride(101,"Cratos");
		BikeRide br1 = new BikeRide(102,"Rez","MH 2305",true);
		CarRide cr1 = new CarRide(103,"Reconin","MH 4567",5,false);
		
//		r1.display();
		br1.display();
		cr1.display();
		System.out.println(br1.calFlare(4.5f));
		System.out.println(cr1.calFlare(6.6f));
		
	}

}
