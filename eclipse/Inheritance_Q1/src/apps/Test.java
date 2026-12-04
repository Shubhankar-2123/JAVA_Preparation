package apps;


import office.staff.Admin;
import office.staff.Employee;
import office.staff.Programer;
import office.staff.SalesManager;
import travellerInterface.iTravelller;


public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee[] arr = new Employee[3];
		
		
		arr[0] =  new SalesManager("Shbhankar",23,04,2005,101,700000,100000,4.5,"UHWAGT387246",12);
		arr[1] =  new Programer("Tom",21,5,2004,102,100000,"Sign ai",30,1000,"OIUWYO4359",6);
		arr[2] =  new Admin("Amey",23,04,2004,103,30000,2000);
		
//		double totalSalary = 0;
//		for(int i = 0 ; i < arr.length ;i++) {
//			
//			arr[i].display();
//			totalSalary+= arr[i].calSalary();
//			System.out.println(arr[i].calSalary());
//			System.out.println("-------------------------------------------------------");
//		}
//		showMoreDetails(arr);
		

//		System.out.println("The total Salary Organization should pay is :"+ totalSalary);
		showTravelDetails(arr);
	}
//	public static void showMoreDetails(Employee [] arr) {
//		for(int i = 0 ;i < arr.length;i++) {
//			if(arr[i] instanceof SalesManager) {
//				arr[i].display();
//				System.out.println(((SalesManager)arr[i]).getTarget());
//			}else if(arr[i] instanceof Programer) {
//				arr[i].display();
//				System.out.println(((Programer)arr[i]).getProjectName());
//			}else if(arr[i] instanceof Admin) {
//				arr[i].display();
//				System.out.println(((Admin)arr[i]).getAllowance());
//			}
//		}
//	}
	
	public static void showTravelDetails(Employee [] arr) {
		for(int i = 0 ; i < arr.length;i++) {
			if(arr[i] instanceof iTravelller) {
				
				
				System.out.println("Name : "+arr[i].getName());
				System.out.println( "Passport Number : "+((iTravelller)arr[i]).getPassportDetails());
				System.out.println( "Travel Hours : "+((iTravelller)arr[i]).getTravelHours());
			}
		}
	}

}
