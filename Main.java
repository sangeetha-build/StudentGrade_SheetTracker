
import java.util.ArrayList;
import java.util.Scanner;

// Student class
class detail {

    String name;
    int mark;
}

// Main class
public class Main {

    // Calculate grade
    static String getGrade(int mark) {

        if (mark >= 90) {
            return "A";
        }
        else if (mark >= 80) {
            return "B";
        }
        else if (mark >= 70) {
            return "C";
        }
        else if (mark >= 50) {
            return "D";
        }
        else {
            return "F";
        }
    }

    // Calculate pass or fail
    static String getResult(int mark) {

        if (mark >= 35) {
            return "Pass";
        }
        else {
            return "Fail";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<detail> students = new ArrayList<>();

        int choice;

        // Main menu
        while (true) {

            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. View Class Summary");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // Add student
                case 1:

                    detail s = new detail();

                    System.out.print("Enter student name: ");
                    s.name = sc.nextLine();

                    System.out.print("Enter student mark: ");
                    s.mark = sc.nextInt();
                    sc.nextLine();

                    if (s.mark < 0 || s.mark > 100) {
                        System.out.println("Invalid mark! Enter 0 to 100.");
                    }
                    else {
                        students.add(s);
                        System.out.println("Student added successfully!");
                    }

                    break;

                // View students
                case 2:

                    if (students.size() == 0) {
                        System.out.println("No students available.");
                    }
                    else {

                        System.out.println("\n===== STUDENT REPORT =====");

                        System.out.printf("%-15s %-10s %-10s %-10s%n",
                                "Name", "Mark", "Grade", "Result");

                        for (int i = 0; i < students.size(); i++) {

                            detail st = students.get(i);

                            System.out.printf("%-15s %-10d %-10s %-10s%n",
                                    st.name,
                                    st.mark,
                                    getGrade(st.mark),
                                    getResult(st.mark));
                        }
                    }

                    break;

                // Class summary
                case 3:

                    if (students.size() == 0) {
                        System.out.println("No student data available.");
                    }
                    else {

                        int total = 0;
                        int highest = students.get(0).mark;
                        int lowest = students.get(0).mark;

                        for (int i = 0; i < students.size(); i++) {

                            int mark = students.get(i).mark;

                            total = total + mark;

                            if (mark > highest) {
                                highest = mark;
                            }

                            if (mark < lowest) {
                                lowest = mark;
                            }
                        }

                        double average =
                                (double) total / students.size();

                        System.out.println("\n===== CLASS SUMMARY =====");

                        System.out.println("Total Students: " + students.size());
                        System.out.println("Total Marks: " + total);
                        System.out.println("Average Mark: " + average);
                        System.out.println("Highest Mark: " + highest);
                        System.out.println("Lowest Mark: " + lowest);
                    }

                    break;

                // Exit
                case 4:

                    System.out.println("Thank you for using Student Grade Tracker!");

                    sc.close();
                    return;

                // Invalid choice
                default:

                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}