package java42_jdbc_project;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        studentDAO dao = new studentDAO();

        while (true) {
            System.out.println("\n=== 🎓 Student Management ===");
            System.out.println("1️⃣ Add Student");
            System.out.println("2️⃣ View Students");
            System.out.println("3️⃣ Update Grade");
            System.out.println("4️⃣ Delete Student");
            System.out.println("5️⃣ Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Grade: ");
                    String grade = sc.nextLine();
                    dao.addStudent(new student(name, age, grade));
                    break;
                case 2:
                    dao.getAllStudents().forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("Student ID to update: ");
                    int idu = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Grade: ");
                    String ng = sc.nextLine();
                    dao.updateStudent(idu, ng);
                    break;
                case 4:
                    System.out.print("Student ID to delete: ");
                    int idd = sc.nextInt();
                    dao.deleteStudent(idd);
                    break;
                case 5:
                    System.out.println("👋 Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}
