

import java.util.Scanner;


		class Student {
		    int id;
		    String name;
		    int marks;

		    Student(int id, String name, int marks) {
		        this.id = id;
		        this.name = name;
		        this.marks = marks;
		    }
		}

		public class StudentManagement {

		    static Student[] students = new Student[10];
		    static int count = 0;

		    static Scanner sc = new Scanner(System.in);

		    public static void main(String[] args) {

		        while (true) {
		            System.out.println("\n--- Student Management System ---");
		            System.out.println("1. Add Student");
		            System.out.println("2. View Students");
		            System.out.println("3. Update Student");
		            System.out.println("4. Delete Student");
		            System.out.println("5. Exit");
		            System.out.print("Enter choice: ");

		            int choice = sc.nextInt();

		            switch (choice) {
		                case 1:
		                    addStudent();
		                    break;
		                case 2:
		                    viewStudents();
		                    break;
		                case 3:
		                    updateStudent();
		                    break;
		                case 4:
		                    deleteStudent();
		                    break;
		                case 5:
		                    System.out.println("Thank You!");
		                    return;
		                default:
		                    System.out.println("Invalid choice!");
		            }
		        }
		    }

		    static void addStudent() {
		        System.out.print("Enter ID: ");
		        int id = sc.nextInt();
		        sc.nextLine();

		        System.out.print("Enter Name: ");
		        String name = sc.nextLine();

		        System.out.print("Enter Marks: ");
		        int marks = sc.nextInt();

		        students[count] = new Student(id, name, marks);
		        count++;
//update code
		        System.out.println("Student Added Successfully!");
		    }

		    static void viewStudents() {
		        if (count == 0) {
		            System.out.println("No students available.");
		            return;
		        }

		        for (int i = 0; i < count; i++) {
		            System.out.println("ID: " + students[i].id +
		                    ", Name: " + students[i].name +
		                    ", Marks: " + students[i].marks);
		        }
		    }

		    static void updateStudent() {
		        System.out.print("Enter ID to update: ");
		        int id = sc.nextInt();

		        for (int i = 0; i < count; i++) {
		            if (students[i].id == id) {
		                sc.nextLine();
		                System.out.print("Enter new name: ");
		                students[i].name = sc.nextLine();

		                System.out.print("Enter new marks: ");
		                students[i].marks = sc.nextInt();

		                System.out.println("Student Updated!");
		                return;
		            }
		        }
		        System.out.println("Student not found!");
		    }

		    static void deleteStudent() {
		        System.out.print("Enter ID to delete: ");
		        int id = sc.nextInt();

		        for (int i = 0; i < count; i++) {
		            if (students[i].id == id) {
		                for (int j = i; j < count - 1; j++) {
		                    students[j] = students[j + 1];
		                }
		                count--;
		                System.out.println("Student Deleted!");
		                return;
		            }
		        }
		        System.out.println("Student not found!");
		    }
		

	}


