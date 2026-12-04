//package app;
//
//import java.time.LocalDate;
//import java.time.Period;
//import java.util.Scanner;
//
//public class DateException {
//
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		System.out.print("Enter the day : ");
//		int day = sc.nextInt();
//		System.out.print("Enter the month : ");
//		int month = sc.nextInt();
//		System.out.print("Enter the year : ");
//		int year = sc.nextInt();
//		
//		LocalDate d1 = LocalDate.of(year, month, day);
//		LocalDate d2 = LocalDate.now();
//		
//		try {
//			 Period yearsDiff = Period.between(d1, d2);
//			 int diff =  yearsDiff.getYears();
//			 
//			 if(diff < 18) {
//				 throw new Exception();
//			 }else {
//				 System.out.println("Date is valid.");
//			 }
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}finally {
//            sc.close(); 
//        }
//
//}


package app;

import java.time.LocalDate;
import java.util.Scanner;

public class DateException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the day : ");
        int day = sc.nextInt();
        System.out.print("Enter the month : ");
        int month = sc.nextInt();
        System.out.print("Enter the year : ");
        int year = sc.nextInt();
        
       
        LocalDate today = LocalDate.now();
        int currentDay = today.getDayOfMonth();
        int currentMonth = today.getMonthValue();
        int currentYear = today.getYear();
        
        try {
//            boolean isUnder18 = false;
            int yearDiff = currentYear - year;
            
            if (yearDiff < 18) {
            	throw new Exception();
            } else {
            	System.out.println("Date is valid.");
            }
   
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sc.close(); 
        }
    }
}

