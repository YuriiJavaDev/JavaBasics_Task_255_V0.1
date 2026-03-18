package com.yurii.pavlenko;

/**
 * Represents a student with protected age data.
 */
public class SchoolStudent {
    private int currentAge;

    /**
     * Constructor to set the initial age.
     */
    public SchoolStudent(int age) {
        this.currentAge = age;
    }

    /**
     * Getter for the current age.
     */
    public int getCurrentAge() {
        return currentAge;
    }

    /**
     * Smart Setter: Only accepts non-negative values.
     */
    public void setCurrentAge(int potentialAge) {
        if (potentialAge < 0) {
            System.out.println("Attention! The student's age cannot be negative. The value has not been updated.");
        } else {
            this.currentAge = potentialAge;
        }
    }
}