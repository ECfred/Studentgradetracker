import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Using ArrayLists to store names and grades (Week 4 Focus)
        ArrayList<String> students = new ArrayList<>();
        ArrayList<Double> grades = new ArrayList<>();
        
        System.out.println("--- Student Grade Tracker ---");
        System.out.println("Enter student names and grades. Type 'done' to finish.");

        while (true) {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();
            if (name.equalsIgnoreCase("done")) break;

            System.out.print("Enter grade for " + name + ": ");
            double grade = scanner.nextDouble();
            scanner.nextLine(); // Clear the buffer

            students.add(name);
            grades.add(grade);
        }

        if (students.isEmpty()) {
            System.out.println("No data entered.");
        } else {
            displayResults(students, grades);
        }
        
        scanner.close();
    }

    public static void displayResults(ArrayList<String> students, ArrayList<Double> grades) {
        double sum = 0;
        double highest = grades.get(0);
        String topStudent = students.get(0);

        System.out.println("\n--- Class Summary ---");
        
        // Looping through collections to process data
        for (int i = 0; i < students.size(); i++) {
            double currentGrade = grades.get(i);
            sum += currentGrade;

            if (currentGrade > highest) {
                highest = currentGrade;
                topStudent = students.get(i);
            }
            System.out.println(students.get(i) + ": " + currentGrade);
        }

        double average = sum / students.size();
        System.out.printf("\nAverage Grade: %.2f%n", average);
        System.out.println("Highest Grade: " + highest + " (" + topStudent + ")");
    }
}
    

