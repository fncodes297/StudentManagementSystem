package com.sms;

import java.util.ArrayList;

public class StudentService {

	ArrayList<Student> students = new ArrayList<>();

	void addStudent(Student s) {

		for (Student existing : students) {

			if (existing.studentId == s.studentId) {
				System.out.println("Student ID already exists!");
				return;
			}
		}

		students.add(s);

		System.out.println("Student added successfully!");
	}

	void displayStudents() {

		for (Student s : students) {

			System.out.println("Student ID: " + s.studentId);
			System.out.println("Student Name: " + s.studentName);
			System.out.println("Course: " + s.course);
			System.out.println("Marks: " + s.marks);

			System.out.println("-------------------");
		}
	}

	void searchStudent(int id) {

		for (Student s : students) {

			if (s.studentId == id) {

				System.out.println("Student Found!");
				System.out.println("Name: " + s.studentName);
				System.out.println("Course: " + s.course);
				System.out.println("Marks: " + s.marks);

				return;
			}
		}

		System.out.println("Student not found!");
	}

	void updateStudent(int id, double newMarks) {

		for (Student s : students) {

			if (s.studentId == id) {

				s.marks = newMarks;

				System.out.println("Student updated successfully!");
				System.out.println("Updated Marks: " + s.marks);

				return;
			}
		}

		System.out.println("Student not found!");
	}

	void deleteStudent(int id) {

		for (int i = 0; i < students.size(); i++) {

			if (students.get(i).studentId == id) {

				students.remove(i);

				System.out.println("Student deleted successfully!");
				return;
			}
		}

		System.out.println("Student not found!");
	}

}