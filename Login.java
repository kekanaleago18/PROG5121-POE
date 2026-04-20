/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.progpoe;

/**
 *
 * @author kekan
 */
public class Login {
    private String username;
    private String password;
    private String cellPhoneNumber;
    private String firstName;
    private String lastName;
    
    //
    public Login(String firstName,String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }
   
    //Check username
    public boolean checkUserName(String username){
        return username.contains("_") && username.length() <=5;
    }
    
    //Check passwordComplexity
    public boolean checkPasswordComplexity(String password){
        if (password.length() <8) return false;
        boolean hasCapitalLetter = false;
        boolean hasNumber = false;
        boolean hasSpecialChar = false;
        
        //Loop
        for (char c : password.toCharArray()){
             if (Character .isUpperCase(c))hasCapitalLetter = true;
            if (Character .isDigit(c)) hasNumber = true;
            //
            if (!Character .isLetterOrDigit(c)) hasSpecialChar = true;
        }
        return hasCapitalLetter && hasNumber && hasSpecialChar;
    }
    //Check cellPhoneNumber
    public boolean checkCellPhoneNumber(String cellPhone){
        if (!cellPhone.startsWith("+27")) return false;
        if(cellPhone.length() != 12) return false;
        
        String digitsOnly = cellPhone.substring(3);
        for (char c : digitsOnly.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
        
    }
    //Register User
    public String registerUser(String username,String password,String cellPhone){
        if (!checkUserName(username)){
            return "Username is not correctly formatted;please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity(password)){
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters,a capital letter,a number, and a special character.";
        }
        if (!checkCellPhoneNumber(cellPhone)){
            return "Cell number is incorrectly formatted or does not contain an international code;please correct the number and try again.";
        }
        this.username =username;
        this.password = password ;
        this.cellPhoneNumber = cellPhone;
        
        return "Username successfully captured.Password successfully captured.Cell number successfully captured.";  
    }
    
    //Login User
    public boolean loginUser(String enteredUsername,String enteredPassword){
        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
    }
    //Return Login Status
    public String returnLoginStatus(String enteredUsername,String enteredPassword){
        if (loginUser(enteredUsername,enteredPassword)) {
            return "Welcome " + firstName + " " + lastName + "it is great to see you again.";
        } else {
            return "Username or password incorrect,please try again.";
        }
    }
}      
        
        
      
    