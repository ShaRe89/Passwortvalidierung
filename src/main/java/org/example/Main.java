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

            ValidationResult result = PasswordValidator.validate(password);

            boolean specialValid = !strict ||
                    PasswordValidator.containsSpecialChar(
                            password, "!@#$%^&*()-_+=?"
                    );

            if (result.valid() && specialValid) {
                System.out.println("Password is valid.");
            } else {
                System.out.println("Password is invalid.");

                for (String reason : result.reasons()) {
                    System.out.println("- " + reason);
                }

                if (!specialValid) {
                    System.out.println("- Special character required.");
                }
            }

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