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

        searchStudent("Anish");

        deleteStudent("Jagrit");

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

    public static void searchStudent(String name) {
    if (students.contains(name)) {
    	System.out.println(name+ " found");
    }
    else {
    	System.out.println(name+ " not found");
}
    }

    public static void deleteStudent(String name) {
    	if (students.remove(name)) {
    		System.out.println(name+" record del successfully");
    	}else
    	{
    		System.out.println(name+" record not found");
    	}
		
	}
}
