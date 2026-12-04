package app;

import java.util.Scanner;

import accountTypes.RecurringAccount;
import accountTypes.SavingAccount;
import utility.Account;

public class Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Fulfills Requirement: Create array of 5 Account objects
        Account[] accounts = new Account[5];

        // Fulfills Requirement: Accept information from user
        for (int i = 0; i < 5; i++) {
            System.out.println("\n--- Entering Details for Account " + (i + 1) + " ---");
            System.out.print("Enter Account Type (1 for Savings, 2 for Recurring): ");
            int type = scanner.nextInt();

            System.out.print("Enter Account Number: ");
            int accno = scanner.nextInt();
            scanner.nextLine(); // Consume newline character

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Initial Balance: ");
            double balance = scanner.nextDouble();

            if (type == 1) {
                accounts[i] = new SavingAccount(accno, name, balance);
            } else {
                System.out.print("Enter Monthly Installment Amount: ");
                float instAmt = scanner.nextFloat();
                System.out.print("Enter Number of Installments: ");
                int noOfInst = scanner.nextInt();
                
                accounts[i] = new RecurringAccount(accno, name, balance, instAmt, noOfInst);
            }

            // Fulfills Requirement: Get withdrawal amount and call withdraw()
            System.out.print("Enter amount to withdraw right now (or 0 if none): ");
            double withdrawAmt = scanner.nextDouble();
            if (withdrawAmt > 0) {
                accounts[i].withDraw(withdrawAmt);
            }
        }

        // Fulfills Requirement: Iterate array and display all Account objects
        System.out.println("\n=============================================");
        System.out.println("       FINAL DISPLAY OF ALL ACCOUNTS        ");
        System.out.println("=============================================");
        for (Account acc : accounts) {
            // Indirectly calling toString() by passing the object directly to println
            System.out.println(acc); 
        }
        
        scanner.close();
    }
}
