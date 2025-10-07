package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class bedtimeStories {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the name of the story file: ");
        String fileName = scn.nextLine();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                System.out.println();
                lineNumber++;
            }
            reader.close();
        } catch (Exception e) {
            System.out.println("File not found: " + fileName);
        }
    }
}
