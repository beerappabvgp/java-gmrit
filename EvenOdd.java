import java.util.Scanner;


// problem statement:

// Write a program which takes number as input and tells whether number is even or odd

public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = sc.nextInt();
        if (number % 2 == 0) {
            System.out.println("Even number ... ");
        } else {
            System.out.println("Odd number ... ");
        }
    }
}