package model;

public class StudentDetials{
	
	private int StudentID;
	private String Name;
	private int Age;
	private String Course;
	
	public StudentDetials(int StudentID,String Name,int Age,String Course){
		this.StudentID = StudentID;
		this.Name = Name;
		this.Age = Age;
		this.Course = Course;
	}

	public int getStudentID() {
		return StudentID;
	}

	public void setStudentID(int studentID) {
		StudentID = studentID;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public int getAge() {
		return Age;
	}

	public void setAge(int age) {
		Age = age;
	}

	public String getCourse() {
		return Course;
	}

	public void setCourse(String course) {
		Course = course;
	}
	
	public void DisplayInfo() {
		System.out.println("Student ID : " + StudentID
				+"\nStudent Name : " + Name 
				+"\nStudent Age : " + Age
				+"\nStudent Course : "+Course);
	}
	
}