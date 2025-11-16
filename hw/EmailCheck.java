package com.java.hw;
import com.java.hw.InvalidEmailException;
import com.java.hw.InvalidUserNameException;

import java.util.Scanner;
public class EmailCheck {
    public static void validateEmail(String email)
            throws InvalidEmailException, InvalidUserNameException {
        int at = email.indexOf('@');
        if (at == -1) {
            throw new InvalidEmailException("Email must contain '@'");
        }
        String username = email.substring(0, at);
        if (username.length() < 8 || username.length() > 14) {
            throw new InvalidUserNameException("Username must be 8 to 14 characters");
        }
        System.out.println("Valid Email!");
    }

    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        try {
            validateEmail(email);
        }
        catch (InvalidEmailException | InvalidUserNameException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}