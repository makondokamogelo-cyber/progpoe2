/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

import java.util.Scanner;
import java.util.Random;
import java.io.FileWriter;

public class Login {

    private String messageID;
    private int messageNumbers;
    private String recipient;
    private String messageText;
    private String messageHash;

    public static int totalMessagesSent = 0;

    private static String[] sentMessages = new String[100];
    private static int messageSub = 0;

    // Message Constructor
    public Login(int messageNumbers, String recipient, String messageText) {

        this.messageNumbers = messageNumbers;
        this.recipient = recipient;
        this.messageText = messageText;

        this.messageID = generateMessageID();
        this.messageHash = createMessageHash();
    }

    // Generate message ID
    private String generateMessageID() {

        Random rand = new Random();

        long id = 1000000000L + (long) (rand.nextDouble() * 1000000000L);

        return String.valueOf(id);
    }

    // Check ID length
    public boolean checkMessageID() {

        return messageID.length() <= 10;
    }

    // Check recipient cell number
    public String checkRecipientCell() {

        if (!recipient.matches("\\+[0-9]{9,11}")
                && !recipient.matches("[0-9]{10}")) {

            return "Phone number is incorrectly formatted or does not contain international code.";
        }

        return "Phone number successfully captured.";
    }

    // Create message hash
    public String createMessageHash() {

        String[] words = messageText.trim().split(" ");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        String firstTwo = messageID.substring(0, 2);

        String hash = firstTwo + ":" + messageNumbers + ":" + firstWord + lastWord;

        return hash.toUpperCase();
    }

    // Check message length
    public String checkMessageLength() {

        if (messageText.length() > 250) {

            int excess = messageText.length() - 250;

            return "Message exceeds 250 characters by "
                    + excess + ". Please reduce size.";
        }

        return "Message is ready to send.";
    }

    // Send, store or delete message
    public String sendMessage() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Please choose an option:");
        System.out.println("1) Send Message");
        System.out.println("2) Disregard Message");
        System.out.println("3) Store Message to send later");

        int choice = scanner.nextInt();

        if (choice == 1) {

            sentMessages[messageSub] = printMessage();

            messageSub++;

            totalMessagesSent++;

            return "Message successfully sent.";

        } else if (choice == 2) {

            return "Message discarded.";

        } else if (choice == 3) {

            storeMessage(messageID, messageHash, recipient, messageText);

            return "Message successfully stored.";

        } else {

            return "Invalid option.";
        }
    }

    // Store message to JSON file
    public static void storeMessage(
            String messageID,
            String messageHash,
            String recipient,
            String messageText) {

        String json = "{\n"
                + "\"messageID\": \"" + messageID + "\",\n"
                + "\"messageHash\": \"" + messageHash + "\",\n"
                + "\"recipient\": \"" + recipient + "\",\n"
                + "\"message\": \"" + messageText + "\"\n"
                + "}";

        try {

            FileWriter writer = new FileWriter("messages.json", true);

            writer.write(json + "\n");

            writer.close();

        } catch (Exception e) {

            System.out.println("Error storing message: " + e.getMessage());
        }
    }

    // Print message
    public String printMessage() {

        return "Message ID: " + messageID + "\n"
                + "Message Hash: " + messageHash + "\n"
                + "Recipient: " + recipient + "\n"
                + "Message: " + messageText;
    }

    // Return total messages sent
    public int returnTotalMessages() {

        return totalMessagesSent;
    }

    // Return all messages sent
    public static String getAllMessages() {

        if (messageSub == 0) {

            return "No messages sent yet.";
        }

        String result = "";

        for (int i = 0; i < messageSub; i++) {

            result += sentMessages[i] + "\n\n";
        }

        return result;
    }

    // Main method for testing
    public static void main(String[] args) {

        Login msg = new Login(
                1,
                "+27123456789",
                "Hello this is a test message"
        );

        System.out.println(msg.checkRecipientCell());

        System.out.println(msg.checkMessageLength());

        System.out.println(msg.sendMessage());

        System.out.println("\nAll Messages:\n");

        System.out.println(getAllMessages());
    }
}