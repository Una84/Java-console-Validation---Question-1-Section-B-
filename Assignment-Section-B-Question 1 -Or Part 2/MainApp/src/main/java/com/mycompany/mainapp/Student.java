/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mainapp;

/**
 *
 * @author RC_Student_lab
 */
public class Student extends Person { 

    private int[] marks; 

    private char gradeLetter; 

  

    public Student(String name, int[] marks) { 

        super(name); 

        this.marks = marks; 

        this.gradeLetter = ' '; 

    } 

  

    public double calculateAverage() { 

        int sum = 0; 

        for (int mark : marks) { 

            sum += mark; 

        } 

        return marks.length > 0 ? (double) sum / marks.length : 0; 

    } 

  

    public void assignGrade() { 

        double avg = calculateAverage(); 

        if (avg >= 75) gradeLetter = 'A'; 

        else if (avg >= 60) gradeLetter = 'B'; 

        else if (avg >= 50) gradeLetter = 'C'; 

        else if (avg >= 40) gradeLetter = 'D'; 

        else gradeLetter = 'F'; 

    } 

  

    public void displayReport() { 

        System.out.println("Name: " + getName()); 

        System.out.print("Marks: "); 

        for (int mark : marks) { 

            System.out.print(mark + " "); 

        } 

        System.out.println("\nAverage: " + calculateAverage()); 

        System.out.println("Grade: " + gradeLetter); 

        System.out.println("----------------------"); 

    } 

  

    public char getGradeLetter() { 

        return gradeLetter; 

    } 

} 

 