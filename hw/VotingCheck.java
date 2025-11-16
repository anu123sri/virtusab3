package com.java.hw;

import java.util.Scanner;

public class VotingCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        try {
            if (age < 18) {
                throw new VotingException("Not eligible for voting (Age must be 18+)");
            }

            System.out.println("Eligible for voting!");

        } catch (VotingException ve) {
            System.out.println("Exception: " + ve.getMessage());
        }
    }
}
