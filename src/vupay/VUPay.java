/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vupay;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * VUPay is the main application class.
 * It prompts the user for a ModuleCode and displays the corresponding course details.
 */
public class VUPay {

    public static void main(String[] args) {

        // ---- Create a Map for fast lookup: ModuleCode -> VUCourses object ----
        Map<String, VUCourses> courses = new HashMap<>();

        // ---- Populate the Map with course data ----
        courses.put("BSF", new VUCourses("BSc. Software Engineering", "BSF", 900000));
        courses.put("BIT", new VUCourses("BSc. Information Technology", "BIT", 750000));
        courses.put("BCS", new VUCourses("BSc. Computer Science", "BCS", 800000));
        courses.put("BCE", new VUCourses("BSc. Computer Engineering", "BCE", 950000));

        // ---- Scanner to read user input from the console ----
        Scanner input = new Scanner(System.in);

        // ---- Prompt the applicant to enter a ModuleCode ----
        System.out.println("=== VUPay Course Lookup ===");
        System.out.print("Enter Module Code (BSF, BIT, BCS, BCE): ");

        // ---- Read and standardize input (trim spaces + convert to uppercase) ----
        String code = input.nextLine().trim().toUpperCase();

        // ---- Decision: if code exists, display course details; else show error message ----
        if (courses.containsKey(code)) {
            System.out.println("\nCourse Details Found:");
            System.out.println(courses.get(code)); // Uses VUCourses.toString()
        } else {
            System.out.println("\nWrong Module Code details");
        }

        // ---- Close the scanner (good practice) ----
        input.close();
    }
}