
package com.sms;

import java.util.Scanner;

public class StudentMain {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		StudentService service = new StudentService();

		int choice;

		do {
			System.out.println("\n===== Student Management System =====");
			System.out.println("1. Add Student");
			System.out.println("2. Display Students");
			System.out.println("3. Search Student");
			System.out.println("4. Update Student");
			System.out.println("5. Delete Student");
			System.out.println("6. Exit");

			System.out.print("Enter your choice: ");
			choice = sc.nextInt();

			switch (choice) {

			case 1:
				System.out.print("Enter Student ID: ");
				int id = sc.nextInt();

				System.out.print("Enter Student Name: ");
				String name = sc.next();

				System.out.print("Enter Course: ");
				String course = sc.next();

				System.out.print("Enter Marks: ");
				double marks = sc.nextDouble();

				Student s = new Student();

				s.studentId = id;
				s.studentName = name;
				s.course = course;
				s.marks = marks;

				service.addStudent(s);
				break;

			case 2:
				service.displayStudents();
				break;

			case 3:
				System.out.print("Enter Student ID to search: ");
				int searchId = sc.nextInt();

				service.searchStudent(searchId);
				break;

			case 4:
				System.out.print("Enter Student ID to update: ");
				int updateId = sc.nextInt();

				System.out.print("Enter New Marks: ");
				double newMarks = sc.nextDouble();

				service.updateStudent(updateId, newMarks);
				break;

			case 5:
				System.out.print("Enter Student ID to delete: ");
				int deleteId = sc.nextInt();

				service.deleteStudent(deleteId);
				break;

			case 6:
				System.out.println("Thank you!");
				break;

			default:
				System.out.println("Invalid choice!");
			}

		} while (choice != 6);

		sc.close();
	}
}
