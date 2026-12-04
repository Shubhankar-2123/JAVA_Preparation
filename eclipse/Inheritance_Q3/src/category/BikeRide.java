package category;

import utility.Ride;

public class BikeRide extends Ride {
	private String bikeNumber;
	private boolean helmetProvided;
	private static int chargesPerKm ;
	static {
		chargesPerKm = 10;
	}
	
	public BikeRide() {
	}
	public BikeRide(int rideid, String customName, String bikeNumber, boolean helmetProvided) {
		super(rideid, customName);
		this.bikeNumber = bikeNumber;
		this.helmetProvided = helmetProvided;
	}
	@Override
	public void display() {
		// TODO Auto-generated method stub
		super.display();
		System.out.println("Bike NUmber = "+bikeNumber);
		System.out.println("Helmet Provided = "+helmetProvided);
	}
	
	public float calFlare(float distance) {
		if(helmetProvided) {
			return (distance * chargesPerKm) + 50;
		}
		return distance * chargesPerKm;
	}
	
	
}
