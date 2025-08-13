/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mainapp;

import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class MainApp {

    public static void main(String[] args) {
          Scanner scanner = new Scanner(System.in); 

  

        System.out.println("Welcome to Student Grading System"); 

        System.out.print("Enter number of students: "); 

        int studentCount = scanner.nextInt(); 

  

        Student[] students = new Student[studentCount]; 

  

        for (int i = 0; i < studentCount; i++) { 

            scanner.nextLine(); // Consume newline 

            System.out.print("Enter name of student " + (i + 1) + ": "); 

            String name = scanner.nextLine(); 

  

            int[] marks = new int[3]; // 3 subjects 

            for (int j = 0; j < marks.length; j++) { 

                System.out.print("Enter mark for subject " + (j + 1) + ": "); 

                marks[j] = scanner.nextInt(); 

            } 

  

            students[i] = new Student(name, marks); 

            students[i].assignGrade(); 

        } 

  

        System.out.println("\n--- Student Report ---"); 

        for (Student student : students) { 

            student.displayReport(); 

        } 

  

        scanner.close(); 

    } 

} 
        
