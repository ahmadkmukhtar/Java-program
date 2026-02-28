package studentmarks;

import java.util.Scanner;

// Interface
interface Result {
    void display();
}

// Parent Class
class Student {
    int totalSubjects;

    public Student(int totalSubjects) {
        this.totalSubjects = totalSubjects;
    }
}

// Child Class
public class StudentMarks extends Student implements Result {

    int total = 0;
    int[] marks;

    public StudentMarks(int totalSubjects) {
        super(totalSubjects);
        marks = new int[totalSubjects];
    }

    // Method to input marks
    public void inputMarks(Scanner sc) {
        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter Marks for Subject " + (i + 1) + ": ");
            int input = sc.nextInt();

            if (input < 0 || input > 100) {
                System.out.println("Invalid Input! Marks must be between 0 and 100.");
                i--; // repeat same subject
            } else {
                marks[i] = input;
                total += input;
            }
        }
    }

    // Overriding display method
    @Override
    public void display() {
        System.out.println("Total marks of the student is: " + total);
        System.out.println("Average marks of the student is:" + (float) total / marks.length);
    }

    // Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Total Subjects: ");
        int totalSubjects = sc.nextInt();

        StudentMarks student = new StudentMarks(totalSubjects);
        student.inputMarks(sc);
        student.display();

        sc.close();
    }
}
