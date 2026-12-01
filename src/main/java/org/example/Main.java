package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        System.out.print("Require special character (y/n)? ");
        boolean strict = scanner.nextLine().equalsIgnoreCase("y");

        boolean valid = strictSecure123!
                ? PasswordValidator.isValidWithSpecialChar(password)
                : PasswordValidator.isValid(password);

        if (valid) {
            System.out.println("Password is valid.");
        } else {
            System.out.println("Password is invalid.");
        }

        scanner.close();
    }
}