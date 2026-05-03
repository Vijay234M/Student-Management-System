package service;

import java.util.ArrayList;
import java.util.Scanner;

import model.StudentDetials;

public class StudentService{
	 
	Scanner scan = new Scanner(System.in);
	
    public static ArrayList<StudentDetials> det = new ArrayList<>();
	static {
		det.add(new StudentDetials(1,"Vijay",23,"Java Developer"));
	}
	
	public void AddNewStudnet(int id , String name , int age ,String course){
		for(StudentDetials s:det) {
			if(s.getStudentID()!=id) {
				det.add(new StudentDetials(id , name , age , course));
				System.out.println("SuccessFully Added");
				return;
			}
		}
		System.out.println("Id already registor");
	}
	
	public void ViewAllStudent() {
		for(StudentDetials s:det) {
			s.DisplayInfo();
		}
	}
	
	public void ViewByStudentId(int studentId){
		for(StudentDetials s:det){
			if(s.getStudentID()==studentId){
				s.DisplayInfo();
				return;
			}
		}		
		System.out.println("Student Not Found");
	}
	
	public void StudentUpdate(int updateid){
		for(StudentDetials s:det){
			if(s.getStudentID()==updateid) {
				s.setStudentID(updateid);
				System.out.print("Enter Name : ");
				String name = scan.nextLine();
				s.setName(name);
				System.out.print("Enter Age : ");
				int age = scan.nextInt();
				s.setAge(age);
				System.out.print("Enter Course : ");
				String course = scan.next();
				s.setCourse(course);
				System.out.println("Successfully Updated !");
				return;
			}	
		}
		System.out.println("ID Not Found");
	}
	
	public void DeleteStudentID(int deleteid) {
		for(StudentDetials s : det) {
			if(s.getStudentID() == deleteid) {
				det.remove(s);
				System.out.println("Removed Successfully");
				return;
			}
		}
		System.out.println("ID Not Found");
	}
}