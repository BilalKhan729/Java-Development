import java.io.*;
import java.util.*;

class Student {
    int id;
    String name;
    String course;
    int marks;

    Student(int id, String name, String course, int marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }
}

public class StudentManagementSystem {

    static final String FILE_NAME = "students.txt";
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void loadFromFile() {
        students.clear();
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                students.add(new Student(
                        Integer.parseInt(d[0]),
                        d[1],
                        d[2],
                        Integer.parseInt(d[3])
                ));
            }
            br.close();
        } catch (Exception e) {
        }
    }

    static void saveToFile() {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME));
            for (Student s : students) {
                pw.println(s.id + "," + s.name + "," + s.course + "," + s.marks);
            }
            pw.close();
        } catch (Exception e) {
            System.out.println("Error saving file");
        }
    }

    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        students.add(new Student(id, name, course, marks));
        saveToFile();
        System.out.println("Student Added");
    }

    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No Records");
            return;
        }

        System.out.println("-------------------------------------------");
        System.out.printf("%-5s %-15s %-15s %-5s%n", "ID", "Name", "Course", "Marks");
        System.out.println("-------------------------------------------");

        for (Student s : students) {
            System.out.printf("%-5d %-15s %-15s %-5d%n", s.id, s.name, s.course, s.marks);
        }

        System.out.println("-------------------------------------------");
    }

    static void searchStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        for (Student s : students) {
            if (s.id == id) {
                System.out.println("ID: " + s.id);
                System.out.println("Name: " + s.name);
                System.out.println("Course: " + s.course);
                System.out.println("Marks: " + s.marks);
                return;
            }
        }
        System.out.println("Student Not Found");
    }

    static void updateStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.id == id) {
                System.out.print("Enter New Name: ");
                s.name = sc.nextLine();

                System.out.print("Enter New Course: ");
                s.course = sc.nextLine();

                System.out.print("Enter New Marks: ");
                s.marks = sc.nextInt();

                saveToFile();
                System.out.println("Student Updated");
                return;
            }
        }
        System.out.println("Student Not Found");
    }

    static void deleteStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            if (it.next().id == id) {
                it.remove();
                saveToFile();
                System.out.println("Student Deleted");
                return;
            }
        }
        System.out.println("Student Not Found");
    }

    public static void main(String[] args) {
        loadFromFile();

        while (true) {
            System.out.println("\n1.Add  2.Display  3.Search  4.Update  5.Delete  6.Exit");
            System.out.print("Choice: ");
            int c = sc.nextInt();

            switch (c) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
