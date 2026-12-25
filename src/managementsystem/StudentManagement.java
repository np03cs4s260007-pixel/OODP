package managementsystem;
import java.util.ArrayList;
public class StudentManagement {
    static ArrayList<String> students = new ArrayList<>();
    public static void main(String[] args) {
        System.out.println("Welcome to Student Management System");
        System.out.println("-------------------------");
        addStudent("Trishala");
        addStudent("Anna");
        addStudent("Swastika");
        displayInfo();
    }
    public static void addStudent(String name) {
        students.add(name);
        System.out.println(name + " added successfully");
    }
    public static void displayInfo() {
        System.out.println("Student list:");
        for (String student : students) {
            System.out.println(student);
        }
    }
}
