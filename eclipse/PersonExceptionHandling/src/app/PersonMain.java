package app;


import utility.Person;

public class PersonMain {

	public static void main(String[] args) {
		try {
			Person p1 = new Person("Shubhankar",21);
			System.out.println("This is the statment is not suppose to print if exception occur.");
		}catch(Exception e) {
			e.printStackTrace();
			System.out.println("The provided name is invalid.");
		}

	}

}
