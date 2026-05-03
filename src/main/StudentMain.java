package main;

import java.util.Scanner;

import service.StudentService;

public class StudentMain{
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		StudentService ss = new StudentService();
		while(true) {
		System.out.println("-------------------------------------------------------------------");
		System.out.println("---Student Management System---\n"
				+ "1.Add Student\n"
				+ "2.View All Student\n"
				+ "3.View Student By ID\n"
				+ "4.Update Student\n"
				+ "5.Delete Student\n"
				+ "6.Exist");
		System.out.print("Enter : ");
		int Choice = scan.nextInt();
		switch(Choice){
		
		case 1:
			System.out.print("Enter Student ID :");
			int id = scan.nextInt();
			System.out.print("Enter Student Name :");
			String name = scan.next();
			System.out.print("Enter Student Age :");
			int age = scan.nextInt();
			System.out.print("Enter Student Course :");
			String course = scan.next();
			ss.AddNewStudnet(id, name, age, course);
			continue;
			
		case 2:
			ss.ViewAllStudent();
			continue;
			
		case 3:
			System.out.print("Enter ID : ");
			int studentid = scan.nextInt();
			ss.ViewByStudentId(studentid);
			continue;
			
		case 4:
			System.out.print("Enter ID : ");
			int updateid = scan.nextInt();
			ss.StudentUpdate(updateid);
			continue;
			
		case 5:
			System.out.print("Enter Id : ");
			int deleteid = scan.nextInt();
			ss.DeleteStudentID(deleteid);
			continue;
			
		case 6:
			System.out.println("Existed...");
			break;
			
			default:
				System.out.println("Invalid Syntax");
				continue;
		}break;
		}
	}
}