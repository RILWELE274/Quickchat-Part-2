

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat;



import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // ================= REGISTER =================
        System.out.println("=== REGISTER ===");

        System.out.print("Enter First Name: ");
        String firstName = input.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = input.nextLine();

        System.out.print("Enter Username: ");
        String username = input.nextLine();

        System.out.print("Enter Password: ");
        String password = input.nextLine();

        System.out.print("Enter Cell Phone Number (+27...): ");
        String cellPhone = input.nextLine();

        Login user = new Login(firstName, lastName, username, password, cellPhone);

        System.out.println(user.registerUser());

        // ================= LOGIN =================
        System.out.println("\n=== LOGIN ===");

        System.out.print("Enter Username: ");
        String loginUsername = input.nextLine();

        System.out.print("Enter Password: ");
        String loginPassword = input.nextLine();

        boolean loginSuccess = user.loginUser(loginUsername, loginPassword);

        System.out.println(user.returnLoginStatus(loginSuccess));

        if (loginSuccess) {

            System.out.println("\nWelcome to QuickChat.");

            int choice = 0;

            while (choice != 3) {

                System.out.println("\n===== MENU =====");
                System.out.println("1. Send Messages");
                System.out.println("2. Show recently sent messages");
                System.out.println("3. Quit");

                System.out.print("Choose option: ");
                choice = input.nextInt();
                input.nextLine();

                switch (choice) {

                    case 1:

                        System.out.print("How many messages would you like to send? ");
                        int totalMessages = input.nextInt();
                        input.nextLine();

                        for (int i = 0; i < totalMessages; i++) {

                            System.out.println("\n===== MESSAGE " + (i + 1) + " =====");

                            System.out.print("Enter recipient number: ");
                            String recipient = input.nextLine();

                            System.out.print("Enter your message: ");
                            String messageText = input.nextLine();

                            Message message = new Message(i, recipient, messageText);

                            System.out.println(message.checkRecipientCell());
                            System.out.println(message.validateMessageLength());

                            if (message.checkMessageID()) {
                                System.out.println("Message ID generated: " + message.getMessageID());
                            }

                            System.out.println("Message Hash: " + message.getMessageHash());

                            System.out.println("\nChoose Option:");
                            System.out.println("1. Send Message");
                            System.out.println("2. Disregard Message");
                            System.out.println("3. Store Message");

                            int option = input.nextInt();
                            input.nextLine();

                            System.out.println(message.sentMessage(option));

                            System.out.println("\n===== MESSAGE DETAILS =====");
                            System.out.println(message.printMessages());
                        }

                        System.out.println("\nTotal Messages Sent: " + Message.returnTotalMessages());
                        break;

                    case 2:
                        System.out.println("Coming Soon.");
                        break;

                    case 3:
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid option.");
                }
            }
        }

        input.close();
    }
}
