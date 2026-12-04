public class StudentDemo{
	public static void main(String [] args){
		Student [] arr;
		arr = new Student[5];

		arr[0] = new Student(101, "Alice", new int[]{90, 85, 88});
        	arr[1] = new Student(102, "Bob", new int[]{78, 82, 80});
        	arr[2] = new Student(103, "Charlie", new int[]{95, 92, 99});
        	arr[3] = new Student(104, "Daisy", new int[]{85, 87, 90});
        	arr[4] = new Student(105, "Ethan", new int[]{60, 70, 65});

		int highest  = 0;
		int index = 0;
		for(int i = 0; i < arr.length ; i++){
			if(highest < arr[i].calMarks()){
				highest = arr[i].calMarks();
				index = i;
			}
		}
		System.out.println("Student With Height Marks ");
		arr[index].display();
		System.out.println("\nStudent Scored :"+highest);
		
		
	}
}