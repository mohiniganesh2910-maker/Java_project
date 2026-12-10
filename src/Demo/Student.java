//Design a student class by identifying essential properties and behaviors of student also,write necessary constructors use it to create array of 5 students and display details of 5 students in tabular format
package Demo;

	class Student1 {
 
	    int rollNo;
	    String name;
	    String course;
	    double marks;

	    Student1(int rollNo, String name, String course, double marks) {
	        this.rollNo = rollNo;
	        this.name = name;
	        this.course = course;
	        this.marks = marks;
	    }

	    void display() {
	        System.out.println(rollNo + "\t" + name + "\t" + course + "\t" + marks);
	    }
	}

	public class Student {

	    public static void main(String[] args) {

	        Student1[] students = new Student1[5];

	        students[0] = new Student1(1, "Riya", "MCA", 85.5);
	        students[1] = new Student1(2, "Priya", "MCA", 91.0);
	        students[2] = new Student1(3, "Amit", "MCA", 78.5);
	        students[3] = new Student1(4, "Sneha", "MCA", 88.0);
	        students[4] = new Student1(5, "Ram", "MCA", 95.5);

	        System.out.println("Roll No\tName\tCourse\tMarks");
	        for (int i = 0; i < 5; i++) {
	            students[i].display();
	        }
	    }
	}
	
