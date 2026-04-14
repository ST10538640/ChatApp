/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
  import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author Student
 */
public class princeproject4 {
   
// Simple Chat Application
public class Princesproject3 {
    
    // Create ArrayLists to store data
    static ArrayList<String> contactNames = new ArrayList<>();
    static ArrayList<String> contactNumbers = new ArrayList<>();
    static ArrayList<String> messageFrom = new ArrayList<>();
    static ArrayList<String> messageTo = new ArrayList<>();
    static ArrayList<String> messageText = new ArrayList<>();
    static ArrayList<String> messageTime = new ArrayList<>();
    
    static Scanner scanner = new Scanner(System.in);
    static String myName = "";
    static String myNumber = "";
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════╗");
        System.out.println("║   SIMPLE CHAT APP          ║");
        System.out.println("║   (Works on any compiler)  ║");
        System.out.println("╚════════════════════════════╝");
        
        // Get user info
        System.out.print("\nEnter your name: ");
        myName = scanner.nextLine();
        
        System.out.print("Enter your phone number: ");
        myNumber = scanner.nextLine();
        
        System.out.println("\n✓ Welcome " + myName + "!");
        
        // Main loop
        while(true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. View Contacts");
            System.out.println("2. Add Contact");
            System.out.println("3. Send Message");
            System.out.println("4. View Messages");
            System.out.println("5. Exit");
            System.out.print("Choose (1-5): ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear the buffer
            
            if(choice == 1) {
                viewContacts();
            }
            else if(choice == 2) {
                addContact();
            }
            else if(choice == 3) {
                sendMessage();
            }
            else if(choice == 4) {
                viewMessages();
            }
            else if(choice == 5) {
                System.out.println("\nGoodbye! Thanks for using Chat App!");
                break;
            }
            else {
                System.out.println("Invalid choice! Try again.");
            }
        }
    }
    
    // Function to view all contacts
    static void viewContacts() {
        System.out.println("\n--- YOUR CONTACTS ---");
        if(contactNames.size() == 0) {
            System.out.println("No contacts yet. Add some!");
        } else {
            for(int i = 0; i < contactNames.size(); i++) {
                System.out.println((i+1) + ". " + contactNames.get(i) + " - " + contactNumbers.get(i));
            }
        }
    }
    
    // Function to add a new contact
    static void addContact() {
        System.out.println("\n--- ADD CONTACT ---");
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter phone number: ");
        String number = scanner.nextLine();
        
        contactNames.add(name);
        contactNumbers.add(number);
        
        System.out.println("✓ " + name + " added to contacts!");
    }
    
    // Function to send a message
    static void sendMessage() {
        if(contactNames.size() == 0) {
            System.out.println("\nNo contacts! Add a contact first.");
            return;
        }
        
        System.out.println("\n--- SEND MESSAGE ---");
        viewContacts();
        
        System.out.print("Select contact number: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        if(choice > 0 && choice <= contactNames.size()) {
            String toName = contactNames.get(choice-1);
            String toNumber = contactNumbers.get(choice-1);
            
            System.out.print("Enter your message: ");
            String message = scanner.nextLine();
            
            // Store the message
            messageFrom.add(myName);
            messageTo.add(toName);
            messageText.add(message);
            
            // Get current time
            java.util.Date date = new java.util.Date();
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("HH:mm:ss");
            messageTime.add(sdf.format(date));
            
            System.out.println("✓ Message sent to " + toName + "!");
        } else {
            System.out.println("Invalid selection!");
        }
    }
    
    // Function to view all messages
    static void viewMessages() {
        System.out.println("\n--- ALL MESSAGES ---");
        if(messageText.size() == 0) {
            System.out.println("No messages yet.");
        } else {
            for(int i = 0; i < messageText.size(); i++) {
                System.out.println("[" + messageTime.get(i) + "] " + 
                                 messageFrom.get(i) + " → " + 
                                 messageTo.get(i) + ": " + 
                                 messageText.get(i));
            }
        }
    }
}
}
