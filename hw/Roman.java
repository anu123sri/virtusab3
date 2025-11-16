package com.java.hw;
//Write a program to display a number from (1 to 9999) in rowman format

import java.util.Scanner;

public class Roman {

    // Method to convert number to Roman
    public static String toRoman(int num) {

        int[] values =     {1000, 900, 500, 400, 100, 90,  50, 40,  10,  9,   5,  4,  1};
        String[] romans = {"M",  "CM","D", "CD","C","XC","L","XL","X","IX","V","IV","I"};

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < values.length; i++) {
            while (num >= values[i]) {
                num -= values[i];
                result.append(romans[i]);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number (1 to 9999): ");
        int num = sc.nextInt();   // ← USER INPUT

        if (num < 1 || num > 9999) {
            System.out.println("Invalid! Enter between 1 and 9999.");
            return;
        }

        // Convert & display
        String roman = toRoman(num);
        System.out.println("Roman Format: " + roman);
    }
}

