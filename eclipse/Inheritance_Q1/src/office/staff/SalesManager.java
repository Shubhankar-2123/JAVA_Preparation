package office.staff;

import travellerInterface.iTravelller;

public class SalesManager extends Employee implements iTravelller {
	
	private double salesTarget;
	private double perComission;
	private String passportNumber;
	private int travelHours;

	public SalesManager() {
		// TODO Auto-generated constructor stub
	}



	



	public SalesManager(String name, int d, int m, int y, int id, double salary, double salesTarget,
			double perComission, String passportNumber, int travelHours) {
		super(name, d, m, y, id, salary);
		this.salesTarget = salesTarget;
		this.perComission = perComission;
		this.passportNumber = passportNumber;
		this.travelHours = travelHours;
	}







	@Override
	public void display() {
		
		super.display();
		System.out.println("Target :"+salesTarget);
		System.out.println("Comission :"+perComission);
	}



	@Override
	public double calSalary() {
		// TODO Auto-generated method stub
		return super.calSalary() + salesTarget * (perComission/100);
	}
	
	
	public double getTarget()
	{
		return salesTarget;
	}







	@Override
	public String getPassportDetails() {
		
		return passportNumber;
	}







	@Override
	public int getTravelHours() {
		// TODO Auto-generated method stub
		return travelHours;
	}	
	
	
}
