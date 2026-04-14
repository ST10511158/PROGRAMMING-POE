/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prog_poe;

/**
 *
 * @author lab_services_student
 */
public class Login {
        // Data fields
    private String userFirstName;
    private String userLastName;
    private String userName;
    private String userPhoneNumber;
    private String password;
    
    // Constructor
    public Login(String userFirstName,String userLastName,String userName,
            String userPhoneNumber,String password){
        this.userFirstName = userFirstName;
        this.userLastName = userLastName;
        this.userName = userName;
        this.userPhoneNumber = userPhoneNumber;
        this.password = password;
    }
    // check username method
    public boolean checkUserName(){
        if(userName.contains("_") && userName.length()<=5){
         return true;   
        }else{
            return false;
        }
    }
    // check password method
    public boolean checkPasswordComplexity(){
        if(password.length()>=8 && password.matches(".*[A-Z].*")&& password.matches(".*[0-9].*")&& 
                password.matches(".*[^a-zA-Z0-9].*")){
            return true;
        }else{
            return false;
        }
    }
    // check cellphone number method
    public boolean checkCellPhoneNumber(){
        if(userPhoneNumber.matches("\\+27\\d{9}")){//regex reffrence source : https://www.baeldung.com/java-regex-validate-phone-numbers
            return true;
        }else{
            return false;
        }
    }
    // user registration method
    public String registerUser(){
        if(checkUserName() == false){
            return "Username is not correctly formatted,please ensure"
                    + " that your username contains an underscore and is no more "
                    + " than five characters in length.";
    }else if(checkPasswordComplexity() == false){
            return "Password is not correctly formatted,please ensure"
                    + " that the password contains at least eight characters, a "
                    + " capital letter, a number, and a special character.";
    }else if(checkCellPhoneNumber() == false){
        return "Cell phone number incorrectly formatted or does not contain "
                + "international code.";
    }else{
        return "Username successfully captured. \nPassword successfully captured. \nCell phone number successfully added.";
    }
    }
    // Login user method
    public boolean loginUser(String userName,String password){
        if (userName.equals(this.userName)&& password.equals(this.password)){
            return true;
        }else{
            return false;
        }
    }
    // login status method
    public String returnLoginStatus(String userName,String password){
        if(loginUser(userName,password)==true){
            return "Welcome " + userFirstName +", "+ userLastName + " it is great to see you again.";
        }else{
            return "Username or password incorrect, please try again";
        }
    }
    
    

}
/*
Refferance list
Baeldung (n.d.) Java Regex to Validate Phone Numbers. Available at: https://www.baeldung.com/java-regex-validate-phone-numbers
 (Accessed: 1 April 2026).

Kumar, R. (n.d.) Build Chat Application in Java. Medium. Available at: https://medium.com/@ravikumar7518989121/build-chat-application-in-java-f8f32c279754
 (Accessed: 11 April 2026).
*/
