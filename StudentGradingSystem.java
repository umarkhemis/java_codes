import java.util.Scanner;
import java.io.*;

// Student class to store student information
class Student {
    String name;
    String rollNumber;
    double[] grades;
    
    // Constructor to create a new student
    public Student(String name, String rollNumber) {
        this.name = name;
        if (rollNumber.length() > 5) {
            System.out.println("Roll number should not exceed 5 characters. Setting to '00000'.");
            this.rollNumber = "00000";
        } else{
            this.rollNumber = rollNumber;
        }
        
        this.grades = new double[5]; // Array for 5 subjects
    }
    
    // Method to calculate total marks
    public double calculateTotal() {
        double total = 0;
        for (int i = 0; i < grades.length; i++) {
            total = total + grades[i];
        }
        return total;
    }
    
    // Method to calculate average marks
    public double calculateAverage() {
        double total = calculateTotal();
        return total / 5;
    }
    
    // Method to determine grade based on average
    public String determineGrade() {
        double average = calculateAverage();
        
        if (average >= 80) {
            return "A";
        } else if (average >= 70) {
            return "B";
        } else if (average >= 60) {
            return "C";
        } else if (average >= 50) {
            return "D";
        } else {
            return "F";
        }
    }
}

public class StudentGradingSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Student[] students = new Student[3]; // Array to store 3 students
        
        System.out.println("=== Student Grading System ===");
        
        // Input student information
        for (int i = 0; i < 3; i++) {
            System.out.println("\nEnter details for Student " + (i + 1) + ":");
            
            System.out.print("Enter student name: ");
            String name = input.nextLine();
            
            System.out.print("Enter roll number: ");
            String rollNumber = input.nextLine();
            
            // Create new student object
            students[i] = new Student(name, rollNumber);
            
            // Input grades for 5 subjects
            System.out.println("Enter grades for 5 subjects:");
            for (int j = 0; j < 5; j++) {
                boolean validInput = false;
                
                while (!validInput) {
                    try {
                        System.out.print("Subject " + (j + 1) + ": ");
                        double grade = input.nextDouble();
                        
                        // Validate grade (0-100)
                        if (grade >= 0 && grade <= 100) {
                            students[i].grades[j] = grade;
                            validInput = true;
                        } else {
                            System.out.println("Please enter a grade between 0 and 100.");
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid input! Please enter a number.");
                        input.next(); // Clear invalid input
                    }
                }
            }
            input.nextLine(); // Clear the newline character
        }
        
        // Save data to file
        saveToFile(students);
        
        // Read and display data from file
        readFromFile();
        
        input.close();
    }
    
    // Method to save student data to file
    public static void saveToFile(Student[] students) {
        try {
            FileWriter writer = new FileWriter("students.txt");
            
            writer.write("=== STUDENT GRADING SYSTEM RESULTS ===\n\n");
            
            for (int i = 0; i < students.length; i++) {
                Student s = students[i];
                
                writer.write("Student " + (i + 1) + ":\n");
                writer.write("Name: " + s.name + "\n");
                writer.write("Roll Number: " + s.rollNumber + "\n");
                writer.write("Grades: ");
                
                // Write all grades
                for (int j = 0; j < s.grades.length; j++) {
                    writer.write(s.grades[j] + " ");
                }
                
                writer.write("\nTotal Marks: " + s.calculateTotal() + "\n");
                writer.write("Average: " + s.calculateAverage() + "\n");
                writer.write("Grade: " + s.determineGrade() + "\n");
                writer.write("------------------------\n\n");
            }
            
            writer.close();
            System.out.println("\nData saved to students.txt successfully!");
            
        } catch (IOException e) {
            System.out.println("Error saving to file: " + e.getMessage());
        }
    }
    
    // Method to read and display data from file
    public static void readFromFile() {
        try {
            FileReader reader = new FileReader("students.txt");
            BufferedReader bufferedReader = new BufferedReader(reader);
            
            System.out.println("\n=== READING FROM FILE ===");
            
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
            
            bufferedReader.close();
            reader.close();
            
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }
}