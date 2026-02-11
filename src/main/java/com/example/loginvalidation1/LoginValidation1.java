package com.example.loginvalidation1;

import java.util.Scanner;

public class LoginValidation1 {

    // Email validation
    public static boolean validEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[a-z]{2,6}$");
    }

    // Password validation
    public static boolean validPass(String pass) {
        return pass.matches("^(?=.*[A-Za-z])(?=.*\\d)(?=.*[@$!%*?&]).{6,}$");
    }
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Your Email ID: ");
        String email = sc.next().trim();   

        System.out.print("Enter Your Password: ");
        String pass = sc.next().trim();    

        String[] products = {"Pencil", "Pen", "Scale"};

        if (!validEmail(email)) {
            System.out.println("Invalid Email Format");
        } 
        else if (!validPass(pass)) {
            System.out.println("Password must contain Minimum 6 characters, "
                    + "At least 1 letter, At least 1 number ,At least 1 special character (@$!%*?&)");
        } 
        else {
            System.out.println("----------------");
            System.out.println("Login Successful");
            System.out.println("----------------");
            System.out.println("Product List:");
            for (String p : products) {
                System.out.println(p);
            }
        }

        sc.close();
    }
}
