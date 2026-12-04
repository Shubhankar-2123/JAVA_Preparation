package office.staff;

import travellerInterface.iTravelller;

public class Programer extends Employee implements iTravelller{

	private String projectTitle ;
	private int extraHours;
	private double chargePerExtraHour;
	private String passportNumber;
	private int travelHours;
	
	
	public Programer() {
		// TODO Auto-generated constructor stub
	}

	



	public Programer(String name, int d, int m, int y, int id, double salary, String projectTitle, int extraHours,
			double chargePerExtraHour, String passportNumber, int travelHours) {
		super(name, d, m, y, id, salary);
		this.projectTitle = projectTitle;
		this.extraHours = extraHours;
		this.chargePerExtraHour = chargePerExtraHour;
		this.passportNumber = passportNumber;
		this.travelHours = travelHours;
	}





	@Override
	public void display() {
		// TODO Auto-generated method stub
		super.display();
		System.out.println("Project Title  :"+projectTitle);
		System.out.println("Extra Hours :"+extraHours);
		System.out.println("Charge Per Extra Hour :"+chargePerExtraHour);
	}

	@Override
	public double calSalary() {
		// TODO Auto-generated method stub
		return super.calSalary() + (extraHours * chargePerExtraHour);
	}
	public String getProjectName() {
		return projectTitle;
	}





	@Override
	public String getPassportDetails() {
		// TODO Auto-generated method stub
		return passportNumber;
	}





	@Override
	public int getTravelHours() {
		// TODO Auto-generated method stub
		return travelHours;
	}
	
}
