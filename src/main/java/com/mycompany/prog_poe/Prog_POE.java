/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prog_poe;

import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class Prog_POE {

    public static void main(String[] args) {
        //Declerations
        String userFirstName;
        String userLastName;
        String username;
        String password;
        String userPhoneNumber;
        // Import scanner object
        Scanner kb = new Scanner(System.in);

        Login login = null; 

        boolean isRegistered = false;

        
        // REGISTRATION LOOP
        while (!isRegistered) {

            System.out.println("Hello, please enter your first name:");
            userFirstName = kb.nextLine();

            System.out.println("Please enter your last name:");
            userLastName = kb.nextLine();

            System.out.println("Hello " + userFirstName + ". Please create a username"
            + " that contains an underscore(_) and is no more than five characters long");
            username = kb.nextLine();

            System.out.println("Please create a password meeting the following requirements:"
            + " \n* At least eight characters long \n* Contain a capital letter "
            + "\n* Contain a number \n* Contain a special character");
            password = kb.nextLine();

            System.out.println("Please enter your cell phone number containing the "
            + "international country code followed by the number, which is "
            + "no more than ten characters long.");
            userPhoneNumber = kb.nextLine();

            login = new Login(userFirstName, userLastName, username, userPhoneNumber, password);

            String result = login.registerUser();
            System.out.println(result);

            isRegistered = result.equals(
                "Username successfully captured. \nPassword successfully captured. \nCell phone number successfully added."
            );
        }

        
        // LOGIN LOOP
        boolean loggedIn = false;

        while (!loggedIn) {

            System.out.println("Enter username:");
            String loginUsername = kb.nextLine();

            System.out.println("Enter password:");
            String loginPassword = kb.nextLine();

            String message = login.returnLoginStatus(loginUsername, loginPassword);
            System.out.println(message);

            loggedIn = message.startsWith("Welcome");
        }

        kb.close();
    }
}
    

    

