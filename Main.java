/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.progpoe;

/**
 *
 * @author kekan
 */
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("===REGISTRATION===");
        
        System.out.println("Enter first name:");
        String firstName = scanner.nextLine();
        
        System.out.println("Enter your last name");
        String lastName = scanner.nextLine();
        
        //LOGIN
        Login user = new Login(firstName , lastName);
        
     
        System.out.println("\n---REGISTRATION--");
        System.out.println("Username must contain '_' and be 5 characters or less.");
        System.out.print("Enter a username: ");
        String username = scanner.nextLine();
        
        System.out.println("Password must at least have 8 char,1 capital letter,1 number,1 special character.");
        System.out.print("Enter a password:");
        String password = scanner.nextLine();
        
        System.out.println("Cell number must be South African format");
        System.out.print("Enter your cell phone number: ");
        String cellPhone = scanner.nextLine();
        
        String registrationResult = user.registerUser(username, password, cellPhone);
        System.out.println("\nResult: + registrationResult");
        
        if (!registrationResult.startsWith("Username successfully entered")) {
            System.out.println("\nPlease fix your errors above and try again.");
            scanner.close();
            return;
        }    
        System.out.println("\n ---LOGIN---");
        System.out.print("Enter your username to log in: ");
        String loginUsername = scanner.nextLine();
        
        System.out.println("Enter your password to log in:");
        String loginPassword = scanner.nextLine();
        
        String loginResult = user.returnLoginStatus(loginUsername, loginPassword);
        System.out.println("\nReult : + loginResult ");
        
        System.out.println("\n========");
        scanner.close();
   }
}
