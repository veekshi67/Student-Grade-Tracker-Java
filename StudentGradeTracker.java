import java.util.*;

class Student {
    int rollNo;
    String name;
    int marks;
    char grade;

    Student(int rollNo, String name, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    char calculateGrade(int marks) {
        if (marks >= 90) return 'A';
        else if (marks >= 75) return 'B';
        else if (marks >= 60) return 'C';
        else if (marks >= 50) return 'D';
        else return 'F';
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("===== Student Grade Tracker =====");

        while (true) {
           System.out.println("1. Add Student");
System.out.println("2. View Report");
System.out.println("3. Delete Student");
System.out.println("4. Update Student");
System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice;
            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input! Enter number.");
                sc.nextLine();
                continue;
            }

            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter roll number: ");
int roll = sc.nextInt();
sc.nextLine();

System.out.print("Enter student name: ");
String name = sc.nextLine();

                    int marks;
                    while (true) {
                        System.out.print("Enter marks (0-100): ");
                        try {
                            marks = sc.nextInt();
                            if (marks >= 0 && marks <= 100) break;
                            else System.out.println("Marks must be between 0-100!");
                        } catch (Exception e) {
                            System.out.println("Invalid input! Enter number.");
                            sc.nextLine();
                        }
                    }

                    students.add(new Student(roll, name, marks));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No data available.");
                        break;
                    }

                    int total = 0;
                    int highest = Integer.MIN_VALUE;
                    int lowest = Integer.MAX_VALUE;

                    System.out.println("\n--- Student Report ---");
                    System.out.println("Total Students: " + students.size());
                    System.out.println("Roll\tName\tMarks\tGrade");
                    
                    for (Student s : students) {
                        System.out.println(s.rollNo + "\t" + s.name + "\t" + s.marks + "\t" + s.grade);
                        total += s.marks;
                        highest = Math.max(highest, s.marks);
                        lowest = Math.min(lowest, s.marks);
                    }

                    double average = (double) total / students.size();

                    System.out.println("\nAverage Marks: " + String.format("%.2f", average));
                    System.out.println("Highest Marks: " + highest);
                    System.out.println("Lowest Marks: " + lowest);

                    break;
               case 3:
    if (students.isEmpty()) {
        System.out.println("No students to delete.");
        break;
    }

    System.out.print("Enter roll number to delete: ");
    int rollToDelete = sc.nextInt();
    sc.nextLine();

    boolean found = false;

    for (int i = 0; i < students.size(); i++) {
        if (students.get(i).rollNo == rollToDelete) {
            students.remove(i);
            found = true;
            System.out.println("Student deleted successfully!");
            break;
        }
    }

    if (!found) {
        System.out.println("Student not found.");
    }
    break;
                case 4:
    if (students.isEmpty()) {
        System.out.println("No students to update.");
        break;
    }

    System.out.print("Enter roll number to update: ");
    int rollToUpdate = sc.nextInt();
    sc.nextLine();

    boolean updated = false;

    for (Student s : students) {
        if (s.rollNo == rollToUpdate) {

            System.out.print("Enter new marks: ");
            int newMarks = sc.nextInt();
            sc.nextLine();

            s.marks = newMarks;
            s.grade = s.calculateGrade(newMarks);

            System.out.println("Student updated successfully!");
            updated = true;
            break;
        }
    }

    if (!updated) {
        System.out.println("Student not found.");
    }
    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }

        }
        
    }
}