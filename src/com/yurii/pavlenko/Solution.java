package com.yurii.pavlenko;

/**
 * Entry point to test the data integrity of SchoolStudent.
 */
public class Solution {

    public static void main(String[] args) {
        // Create a student with an initial age of 10
        SchoolStudent student = new SchoolStudent(10);

        // Attempt to set an invalid negative age
        student.setCurrentAge(-5);

        // Verify that the age remains 10
        System.out.println(student.getCurrentAge());

        // Update with a valid age
        student.setCurrentAge(15);

        // Verify the successful update
        System.out.println(student.getCurrentAge());
    }
}