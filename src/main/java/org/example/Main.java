package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1 - Validate password");
        System.out.println("2 - Generate password");
        System.out.print("Select option: ");

        String option = scanner.nextLine();

        if (option.equals("1")) {
            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            System.out.print("Require special character (y/n)? ");
            boolean strict = scanner.nextLine().equalsIgnoreCase("y");

            boolean valid = strict
                    ? PasswordValidator.isValidWithSpecialChar(password)
                    : PasswordValidator.isValid(password);

            System.out.println(valid ? "Password is valid." : "Password is invalid.");

        } else if (option.equals("2")) {
            System.out.print("Password length: ");

            try {
                int length = Integer.parseInt(scanner.nextLine());

                String password = PasswordValidator.generateSecurePassword(
                        length, "!@#$%^&*()-_+=?"
                );

                System.out.println("Generated password: " + password);

            } catch (IllegalArgumentException e) {
                System.out.println("Invalid password length. Minimum is 8.");
            }

        } else {
            System.out.println("Invalid option.");
        }

        scanner.close();
    }
}