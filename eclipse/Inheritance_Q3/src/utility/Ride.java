package utility;

public abstract class Ride {
	private int rideid;
	private String customName;
	
	
	public Ride() {
	}


	public Ride(int rideid, String customName) {
		this.rideid = rideid;
		this.customName = customName;
	}
	public void display() {
		System.out.println("Id = "+rideid);
		System.out.println("Custom Name = "+customName);
	}
	public abstract float calFlare(float distance);
}
