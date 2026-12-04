public class Student{
	private int sid;
	private String name;
	private int [] marks;

	public Student(){
		sid = 0;
		name = " ";
		marks = new int[1];
	}
	public Student(int id, String n, int [] m){
		sid = id;
		name = n;
		marks = m;
	}

	public void display(){
		System.out.println("Student id : "+sid);
		System.out.println("Student name : "+name);
		System.out.print("Student marks : ");
		for(int i = 0; i < marks.length ; i++){
			System.out.print(marks[i]+" ");
		}
	}
	public int calMarks(){
		int total = 0;
		for(int i = 0; i < marks.length ; i++){
			total +=marks[i];		
		}
		return total/marks.length;
	}
}
