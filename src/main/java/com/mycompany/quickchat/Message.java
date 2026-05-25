

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package com.mycompany.quickchat;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

/**
 *
 * @author Student
 */
public class Message {

    private String messageID;
    private int messageNumber;
    private String recipient;
    private String message;
    private String messageHash;

    private static int totalMessages = 0;

    // Constructor
    public Message(int messageNumber,
                   String recipient,
                   String message) {

        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.message = message;

        generateMessageID();
        createMessageHash();
    }

    // Generate random 10-digit message ID
    private void generateMessageID() {

        Random random = new Random();

        long number = 1000000000L + (Math.abs(random.nextLong()) % 9000000000L);

        messageID = String.valueOf(number);
    }

    // Check Message ID
    public boolean checkMessageID() {
        return messageID != null && messageID.length() == 10;
    }

    // Check Recipient Number
    public String checkRecipientCell() {

        if (recipient.matches("^\\+27\\d{9}$")) {
            return "Cell phone number successfully captured.";
        }

        return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
    }

    // Check Message Length
    public String validateMessageLength() {

        if (message.length() <= 250) {
            return "Message ready to send.";
        }

        int excess = message.length() - 250;

        return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
    }

    // Create Message Hash
    public String createMessageHash() {

        String[] words = message.trim().split("\\s+");

        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();

        messageHash =
                messageID.substring(0, 2)
                + ":"
                + messageNumber
                + ":"
                + firstWord
                + lastWord;

        return messageHash;
    }

    // Send Message
    public String sentMessage(int option) {

        switch (option) {

            case 1:
                totalMessages++;
                return "Message successfully sent.";

            case 2:
                return "Press 0 to delete the message.";

            case 3:
                storeMessage();
                return "Message successfully stored.";

            default:
                return "Invalid option.";
        }
    }

    // Print Message Details
    public String printMessages() {

        return "Message ID: " + messageID
                + "\nMessage Hash: " + messageHash
                + "\nRecipient: " + recipient
                + "\nMessage: " + message;
    }

    // Return Total Messages
    public static int returnTotalMessages() {
        return totalMessages;
    }

    // Store Message In JSON File
    public void storeMessage() {

        try {

            FileWriter file = new FileWriter("storedMessages.json", true);

            file.write("{\n");
            file.write("\"MessageID\": \"" + messageID + "\",\n");
            file.write("\"MessageHash\": \"" + messageHash + "\",\n");
            file.write("\"Recipient\": \"" + recipient + "\",\n");
            file.write("\"Message\": \"" + message + "\"\n");
            file.write("}\n");

            file.close();

        } catch (IOException e) {
            System.out.println("Error storing message.");
        }
    }

    // Getters
    public String getMessageHash() {
        return messageHash;
    }

    public String getMessageID() {
        return messageID;
    }
}