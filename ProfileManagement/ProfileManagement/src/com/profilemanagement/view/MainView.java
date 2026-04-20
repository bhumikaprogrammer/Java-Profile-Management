package com.profilemanagement.view;

import com.profilemanagement.controller.UserController;

import java.util.Scanner;

public class MainView {

    private UserController controller = new UserController();
    private Scanner scanner = new Scanner(System.in);

    public void startProgram() {
        int choice;
        do {
            showMenu();
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume the newline

            switch (choice) {
                case 1 -> addUser();
                case 2 -> viewAllUsers();
                case 3 -> viewUserById();
                case 4 -> System.out.println("\nThank you!");
                default -> System.out.println("Invalid option! Please choose 1-4.");
            }
        } while (choice != 4);

        scanner.close();
    }

    public void showMenu() {
        System.out.println("\n=== PROFILE MANAGEMENT SYSTEM ===");
        System.out.println("1. Add User Profile");
        System.out.println("2. View All Users");
        System.out.println("3. View My Profile (by ID)");
        System.out.println("4. Exit");
        System.out.println("=================================");
    }

    public void addUser() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        boolean success = controller.addUser(name, email, password);
        if (success) {
            System.out.println("User profile added successfully!");
        } else {
            System.out.println("Failed to add user. Check errors above.");
        }
    }

    public void viewAllUsers() {
        System.out.println("\n--- All Stored User Profiles ---");
        controller.showAllUsers();
    }

    public void viewUserById() {
        System.out.print("Enter User ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        controller.showUserById(id);
    }

    // This is how we run the program
    public static void main(String[] args) {
        MainView app = new MainView();
        app.startProgram();
    }
}