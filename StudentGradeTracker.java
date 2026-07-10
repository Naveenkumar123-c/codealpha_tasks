import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int mark;

    Student(String name, int mark) {
        this.name = name;
        this.mark = mark;
    }

    String getGrade() {
        if (mark >= 90)
            return "A+";
        else if (mark >= 80)
            return "A";
        else if (mark >= 70)
            return "B";
        else if (mark >= 60)
            return "C";
        else if (mark >= 50)
            return "D";
        else
            return "Fail";
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("====================================");
        System.out.println("     STUDENT GRADE TRACKER");
        System.out.println("====================================");

        System.out.print("Enter Number of Students: ");
        int n = sc.nextInt();
        sc.nextLine();

        int total = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        String topper = "";
        String lowStudent = "";

        for (int i = 1; i <= n; i++) {

            System.out.println("\nStudent " + i);

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Mark (0-100): ");
            int mark = sc.nextInt();
            sc.nextLine();

            students.add(new Student(name, mark));

            total += mark;

            if (mark > highest) {
                highest = mark;
                topper = name;
            }

            if (mark < lowest) {
                lowest = mark;
                lowStudent = name;
            }
        }

        double average = (double) total / n;

        System.out.println("\n====================================");
        System.out.println("        STUDENT REPORT");
        System.out.println("====================================");

        System.out.printf("%-15s %-10s %-10s\n", "Name", "Mark", "Grade");

        for (Student s : students) {
            System.out.printf("%-15s %-10d %-10s\n",
                    s.name, s.mark, s.getGrade());
        }

        System.out.println("------------------------------------");
        System.out.printf("Average Marks : %.2f\n", average);
        System.out.println("Highest Marks : " + highest + " (" + topper + ")");
        System.out.println("Lowest Marks  : " + lowest + " (" + lowStudent + ")");
        System.out.println("Total Students: " + n);
        System.out.println("====================================");

        sc.close();
    }
}