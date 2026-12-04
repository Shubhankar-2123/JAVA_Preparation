//package app;
//import utitility.Course;
//import utitility.Student;
//
//public class Test {
//    public static void main(String[] args) {
//        // 1. Create an array of 5 students with sample data
//        Student[] studentArray = new Student[5];
//        studentArray[0] = new Student(101, "Alice", 85.5f);
//        studentArray[1] = new Student(102, "Bob", 92.4f);
//        studentArray[2] = new Student(103, "Charlie", 78.9f);
//        studentArray[3] = new Student(104, "David", 95.6f); // Highest score
//        studentArray[4] = new Student(105, "Eva", 89.2f);
//
//        Course c1 = new Course(5001, "Computer Science", studentArray);
//
//        Student topStudent = c1.getTopper();
//
//      
//        System.out.println("--- Course Topper Details ---");
//        if (topStudent != null) {
//            System.out.println(topStudent); 
//        } else {
//            System.out.println("No students found in this course.");
//        }
//    }
//}