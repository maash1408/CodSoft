

import java.util.ArrayList;
import java.util.Scanner;

class Student{
	String name;
	String rollNumber;
	String grade;
	
	Student(String name, String rollNumber, String grade){
		this.name = name;
		this.rollNumber = rollNumber;
		this.grade = grade;
	}
	
	void display() {
		System.out.println("Name : " + name +  ", Roll Number : " + rollNumber + ", Grade : " + grade);
	}
}

class StudentManagementSystem{
	ArrayList<Student>students = new ArrayList<>();
	Scanner sc = new Scanner(System.in);
	
	void addStudent() {
		System.out.print("Enter your name: ");
		String name = sc.nextLine();	
		System.out.print("Enter your roll number: ");
		String rollNumber = sc.nextLine();
		System.out.print("Enter your grade: ");
		String grade = sc.nextLine();
		students.add(new Student(name, rollNumber, grade));
	}
	
	void removeStudent() {
		System.out.print("Enter the roll number to remove: ");
		String rollNumber = sc.nextLine();
		students.removeIf(student -> student.rollNumber.equals(rollNumber));
	}
	
	void searchStudent() {
		System.out.print("Enter the roll number to search: ");
		String rollNumber = sc.nextLine();
		students.forEach(student ->{
			if(student.rollNumber.equals(rollNumber)) {
				student.display();
			}
		});
	}
	
	void displayAll() {
		students.forEach(Student::display);
	}
	
	void run() {
		while(true) {
			System.out.println("\n 1. Add Student ");
			System.out.println(" 2. Remove Student ");
			System.out.println(" 3. Search Student ");
			System.out.println(" 4. Display All ");
			System.out.println(" 5. Exit ");
			System.out.println(" Enter an option : ");
			int option = sc.nextInt();
			sc.nextLine();
			
		switch(option) {
		case 1 :
			addStudent();
		case 2 :
			removeStudent();
		case 3 :
			searchStudent();
		case 4 :
			displayAll();
		case 5 : {
			System.out.println("Exiting...");
			return;
		}
		default :
			System.out.println("Invalid option.");
		}
		}
	}
}
public class Main {
	public static void main(String[] args) {
		StudentManagementSystem sms = new StudentManagementSystem();
		sms.run();
	}
}

