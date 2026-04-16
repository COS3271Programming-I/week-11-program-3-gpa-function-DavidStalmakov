package projectdavid;
import java.util.Scanner;

///// GPA Calculator
public class MyClass {
    
	static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int numCourses = getCourseCount();

        double[] grades = new double[numCourses];
        double[] credits = new double[numCourses];

        for (int i = 0; i < numCourses; i++) {
            System.out.println("\nCourse " + (i + 1));

            grades[i] = getGrade();
            credits[i] = getCredits();
        }

        double gpa = computeGPA(grades, credits);

        System.out.printf("\nYour GPA is: %.2f\n", gpa);
    }

    static double computeGPA(double[] grades, double[] credits) {
        double totalPoints = 0;
        double totalCredits = 0;

        for (int i = 0; i < grades.length; i++) {
            totalPoints += grades[i] * credits[i];
            totalCredits += credits[i];
        }

        return totalPoints / totalCredits;
    }

    public static int getCourseCount() {
        int num;

        while (true) {
            System.out.print("Enter number of courses: ");

            while (!input.hasNextInt()) {
                System.out.print("Invalid input. Enter an integer: ");
                input.next();
            }

            num = input.nextInt();

            if (num > 0) {
                return num;
            } else {
                System.out.println("Must be at least 1 course.");
            }
        }
    }

    public static double getGrade() {
        double grade;

        while (true) {
            System.out.print("Enter grade (0.0 - 4.0): ");

            while (!input.hasNextDouble()) {
                System.out.print("Invalid input. Enter a number: ");
                input.next();
            }

            grade = input.nextDouble();

            if (grade >= 0.0 && grade <= 4.0) {
                return grade;
            } else {
                System.out.println("Grade must be between 0.0 and 4.0.");
            }
        }
    }

    public static double getCredits() {
        double credits;

        while (true) {
            System.out.print("Enter credits: ");

            while (!input.hasNextDouble()) {
                System.out.print("Invalid input. Enter a number: ");
                input.next();
            }

            credits = input.nextDouble();

            if (credits > 0) {
                return credits;
            } else {
                System.out.println("Credits must be positive.");
            }
        }
    }
}
    
    