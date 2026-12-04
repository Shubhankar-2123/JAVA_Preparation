package category;

import utility.Ride;

public class CarRide extends Ride {
	private String carNumber;
	private int seatingCapacity;
	private boolean acAvailable;
	private static int chargesPerKm ;
	static {
		chargesPerKm = 18;
	}
	
	public CarRide() {
	}
	public CarRide(int rideid, String customName, String carNumber, int seatingCapacity, boolean acAvailable) {
		super(rideid, customName);
		this.carNumber = carNumber;
		this.seatingCapacity = seatingCapacity;
		this.acAvailable = acAvailable;
	}
	@Override
	public void display() {
		// TODO Auto-generated method stub
		super.display();
		System.out.println("Car Number = "+carNumber);
		System.out.println("Seating Capacity = "+seatingCapacity);
		System.out.println("AC= "+acAvailable);
	}
	public float calFlare(float distance) {
		if(acAvailable) {
			return distance * (chargesPerKm + 3);
		}
		return distance * chargesPerKm;
		
	}
	
	
}
