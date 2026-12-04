package app;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Set;
import java.util.TreeSet;

import utility.Mail;

public class MailDemo {

	public static void main(String[] args) {
		
		Set<Mail> mset = new TreeSet<Mail>();
		
		mset.add(new Mail(111333445, "John", "Meeting Agenda", "Please review the attached agenda for tomorrow's sync.", LocalDateTime.of(LocalDate.now(), LocalTime.of(9, 15))));
		mset.add(new Mail(111333446, "Sarah", "Project Update", "The designs are ready for your final approval.", LocalDateTime.of(LocalDate.now(), LocalTime.of(10, 42))));
		mset.add(new Mail(111333447, "David", "Lunch?", "Hey, are you free for a quick bite around noon?", LocalDateTime.of(LocalDate.now(), LocalTime.of(11, 30))));
		mset.add(new Mail(111333448, "Elena", "Code Review", "I left a few comments on your latest pull request.", LocalDateTime.of(LocalDate.now(), LocalTime.of(13, 0))));
		mset.add(new Mail(111333449, "Michael", "Urgent Query", "Do you have the latest API credentials handy?", LocalDateTime.of(LocalDate.now(), LocalTime.of(14, 10))));
		mset.add(new Mail(111333450, "Priya", "Weekend Plans", "Let's plan the road trip this Saturday morning.", LocalDateTime.of(LocalDate.now(), LocalTime.of(16, 25))));
		mset.add(new Mail(111333451, "Chris", "Invoice #402", "Attached is the invoice for this month's services.", LocalDateTime.of(LocalDate.now(), LocalTime.of(17, 50))));
		mset.add(new Mail(111333452, "Aisha", "Happy Birthday!", "Wishing you a fantastic day ahead! Let's celebrate soon.", LocalDateTime.of(LocalDate.now(), LocalTime.of(18, 0))));
		mset.add(new Mail(111333453, "Kevin", "Flight Details", "Here is my itinerary for the upcoming conference.", LocalDateTime.of(LocalDate.now(), LocalTime.of(19, 15))));
		mset.add(new Mail(111333454, "Emma", "Quick Question", "Did we finalise the budget for the Q4 marketing campaign?", LocalDateTime.of(LocalDate.now(), LocalTime.of(20, 45))));
		
		for(Mail m: mset) {
			
			System.out.println(m);
		}
	}

}
