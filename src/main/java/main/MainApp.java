package main;

import dao.StudentDAO;
import dao.StudentDAOImpl;
import model.Student;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAOImpl();

        while (true) {

            System.out.println("\n====== STUDENT MENU ======");
            System.out.println("1 Add Student");
            System.out.println("2 View All Students");
            System.out.println("3 Search Student By ID");
            System.out.println("4 Update Student");
            System.out.println("5 Delete Student");
            System.out.println("6 Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // ✅ ADD
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    dao.addStudent(new Student(id, name, email, marks));
                    break;

                // ✅ VIEW ALL
                case 2:
                    System.out.println("\nAll Students:");
                    dao.getAllStudents().forEach(System.out::println);
                    break;

                // ✅ SEARCH
                case 3:
                    System.out.print("Enter ID to search: ");
                    int sid = sc.nextInt();

                    Student found = dao.getStudentById(sid);

                    if (found != null)
                        System.out.println(found);
                    else
                        System.out.println("Student not found");
                    break;

                // ✅ UPDATE
                case 4:
                    System.out.print("Enter ID to update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    String uname = sc.nextLine();

                    System.out.print("New Email: ");
                    String uemail = sc.nextLine();

                    System.out.print("New Marks: ");
                    int umarks = sc.nextInt();

                    dao.updateStudent(new Student(uid, uname, uemail, umarks));
                    break;

                // ✅ DELETE
                case 5:
       System.out.print("Enter ID to delete: ");
                    int did = sc.nextInt();
                    dao.deleteStudent(did);
                    break;

                // ✅ EXIT
                case 6:
                    System.out.println("Goodbye 👋");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
