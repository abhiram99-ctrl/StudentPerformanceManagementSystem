import java.util.*;

// Student Model
class Student {
    private int id;
    private String name;
    private Map<String, Integer> subjectMarks;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.subjectMarks = new HashMap<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public Map<String, Integer> getSubjectMarks() { return subjectMarks; }

    public void addOrUpdateMarks(String subject, int marks) {
        subjectMarks.put(subject.toLowerCase(), marks);
    }

    public double getAverage() {
        if (subjectMarks.isEmpty()) return 0;

        int sum = 0;
        for (int mark : subjectMarks.values()) {
            sum += mark;
        }
        return (double) sum / subjectMarks.size();
    }

    public String getGrade() {
        double avg = getAverage();

        if (avg >= 90) return "A";
        else if (avg >= 75) return "B";
        else if (avg >= 60) return "C";
        else return "D";
    }
}


// Main Application
public class Main {

    static Map<Integer, Student> studentMap = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add/Update Marks");
            System.out.println("3. View Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Sort Students");
            System.out.println("7. Top Performers");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Enter number only.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: addMarks(); break;
                case 3: viewStudent(); break;
                case 4: deleteStudent(); break;
                case 5: searchStudent(); break;
                case 6: sortStudents(); break;
                case 7: topPerformers(); break;
                case 0:
                    System.out.println("Thank you! Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // ✅ Add Student
    static void addStudent() {
        System.out.print("Enter ID: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid ID");
            sc.next();
            return;
        }

        int id = sc.nextInt();

        if (studentMap.containsKey(id)) {
            System.out.println("Duplicate ID not allowed!");
            return;
        }

        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Name cannot be empty");
            return;
        }

        studentMap.put(id, new Student(id, name));
        System.out.println("Student added successfully");
    }

    // ✅ Add Marks
    static void addMarks() {
        System.out.print("Enter Student ID: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid ID");
            sc.next();
            return;
        }

        int id = sc.nextInt();

        Student s = studentMap.get(id);

        if (s == null) {
            System.out.println("Student not found");
            return;
        }

        sc.nextLine();
        System.out.print("Enter Subject: ");
        String subject = sc.nextLine();

        if (subject.trim().isEmpty()) {
            System.out.println("Subject cannot be empty");
            return;
        }

        System.out.print("Enter Marks: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid marks input");
            sc.next();
            return;
        }

        int marks = sc.nextInt();

        if (marks < 0 || marks > 100) {
            System.out.println("Marks should be between 0 and 100");
            return;
        }

        s.addOrUpdateMarks(subject, marks);
        System.out.println("Marks added/updated");
    }

    // ✅ View Student
    static void viewStudent() {
        System.out.print("Enter ID: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input");
            sc.next();
            return;
        }

        int id = sc.nextInt();

        Student s = studentMap.get(id);

        if (s == null) {
            System.out.println("Student not found");
            return;
        }

        System.out.println("ID: " + s.getId());
        System.out.println("Name: " + s.getName());

        if (s.getSubjectMarks().isEmpty()) {
            System.out.println("No marks available");
        } else {
            System.out.println("Marks:");
            for (Map.Entry<String, Integer> e : s.getSubjectMarks().entrySet()) {
                System.out.println(e.getKey() + " : " + e.getValue());
            }
        }

        System.out.println("Average: " + s.getAverage());
        System.out.println("Grade: " + s.getGrade());
    }

    // ✅ Delete Student (simplified + safe)
    static void deleteStudent() {
        System.out.print("Enter ID: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input");
            sc.next();
            return;
        }

        int id = sc.nextInt();

        if (studentMap.remove(id) != null) {
            System.out.println("Student removed successfully");
        } else {
            System.out.println("Student not found");
        }
    }

    // ✅ Search Student
    static void searchStudent() {
        System.out.print("Enter ID: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input");
            sc.next();
            return;
        }

        int id = sc.nextInt();

        Student s = studentMap.get(id);

        if (s != null) {
            System.out.println("Found: " + s.getName());
        } else {
            System.out.println("Not found");
        }
    }

    // ✅ Sort Students
    static void sortStudents() {

        if (studentMap.isEmpty()) {
            System.out.println("No students available to sort.");
            return;
        }

        List<Student> list = new ArrayList<>(studentMap.values());

        System.out.println("1. Sort by ID");
        System.out.println("2. Sort by Name");
        System.out.println("3. Sort by Average");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input");
            sc.next();
            return;
        }

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                list.sort(Comparator.comparingInt(Student::getId));
                break;
            case 2:
                list.sort(Comparator.comparing(Student::getName));
                break;
            case 3:
                list.sort((a, b) -> Double.compare(b.getAverage(), a.getAverage()));
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }

        System.out.println("\n--- Sorted Students ---");
        for (Student s : list) {
            System.out.println(s.getId() + " - " + s.getName() + " - " + s.getAverage());
        }
    }

    // ✅ Top Performers
    static void topPerformers() {

        if (studentMap.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.print("Enter N: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input");
            sc.next();
            return;
        }

        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number");
            return;
        }

        PriorityQueue<Student> pq = new PriorityQueue<>(
                (a, b) -> Double.compare(b.getAverage(), a.getAverage())
        );

        pq.addAll(studentMap.values());

        int count = 0;
        while (!pq.isEmpty() && count < n) {
            Student s = pq.poll();
            System.out.println(s.getName() + " - " + s.getAverage());
            count++;
        }
    }
}