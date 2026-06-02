import java.util.Scanner;

// Problem Statement:
// An ATM allows only 3 attempts to enter the correct PIN.
// Take the PIN as input from the user.
// If the PIN is correct → show success message and stop.
// If the PIN is wrong   → show remaining attempts.
// If all 3 attempts are used → block the card.
// Correct PIN is 1234.

public class ATMPinSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int correctPin = 1234;
        int maxAttempts = 3;
        int attempts = 0;

        for (int i = 1; i <= maxAttempts; i++) {
            System.out.println("Enter your pin: ");
            int enteredPin = sc.nextInt();
            attempts += 1;
            if (enteredPin == correctPin) {
                System.out.println("Suceess!!!!");
                return;
            } else {
                System.out.println("WronPIN! Attempts remaining : " + (maxAttempts - attempts));
            }
        }
        System.out.println("Card blocked ! Too many wrong attempts....");
    }
}