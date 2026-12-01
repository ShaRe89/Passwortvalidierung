package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1 - Validate password");
        System.out.println("2 - Generate password");
        System.out.println("3 - Check character groups");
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

        } else if (option.equals("3")) {
            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            System.out.print("Minimum character groups (1-4): ");

            try {
                int groups = Integer.parseInt(scanner.nextLine());

                if (groups < 1 || groups > 4) {
                    System.out.println("Invalid group count.");
                } else {
                    boolean valid = PasswordValidator
                            .hasMinCharacterGroups(password, groups);

                    System.out.println(valid
                            ? "Enough character groups."
                            : "Not enough character groups.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid group count.");
            }

        } else {
            System.out.println("Invalid option.");
        }

        scanner.close();
    }
}