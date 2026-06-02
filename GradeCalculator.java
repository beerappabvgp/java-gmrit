import java.util.Scanner;


// Problem Statement:
// Take a student's marks (0 to 100) as input from the user.
// Calculate and display the grade based on the following rules:
// 90 and above → A+
// 80 to 89     → A
// 70 to 79     → B
// 60 to 69     → C
// 50 to 59     → D
// Below 50     → F (Fail)


public class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks: ");
        int marks = sc.nextInt();
        if ((marks > 100) || (marks < 0)) {
            System.out.println("Invalid marks !!!");
        } else {
                if (marks >= 90) {
                System.out.println("A+ grade");
            }  else if((marks >= 80) && (marks <= 89)) {
                System.out.println("A");
            } else if ((marks >= 70) && (marks <= 79)) {
                System.out.println("B");
            } else if ((marks >= 60) && (marks <= 69)) {
                System.out.println("C grade");
            } else if ((marks >= 50) && (marks <= 59)) {
                System.out.println("D grade");
            } else if (marks < 50) {
                System.out.println("Fail ... ");
            } 
        }
        
    }
}