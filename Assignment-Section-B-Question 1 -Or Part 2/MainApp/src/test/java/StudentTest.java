/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

// StudentTest.java 

import com.mycompany.mainapp.Student;
import static org.junit.jupiter.api.Assertions.*; 

import org.junit.jupiter.api.Test; 

  

public class StudentTest { 

    @Test 

    public void testAverageCalculation() { 

        Student student = new Student("Test", new int[]{80, 90, 100}); 

        assertEquals(90.0, student.calculateAverage(), 0.01); 

    } 

  

    @Test 

    public void testGradeAssignmentA() { 

        Student student = new Student("Test", new int[]{85, 90, 95}); 

        student.assignGrade(); 

        assertEquals('A', student.getGradeLetter()); 

    } 

  

    @Test 

    public void testGradeAssignmentF() { 

        Student student = new Student("Test", new int[]{30, 35, 25}); 

        student.assignGrade(); 

        assertEquals('F', student.getGradeLetter()); 

    } 

} 