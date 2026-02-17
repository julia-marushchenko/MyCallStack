/**
 *   Java program to demonstrate method calling.
 */

package com.mymethods;

/**
 *   Java program to demonstrate method overloading.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Calling all methods from class Main.
        Main.firstMethod(); // Output: First method. /nSecond method. /nThird method. /nFourth method.

    }

    static void firstMethod () {

        System.out.println("First method.");
        secondMethod();
    }

    static void secondMethod () {

        System.out.println("Second method.");
        thirdMethod();
    }

    static void thirdMethod () {

        System.out.println("Third method.");
        fourthMethod();
    }

    static void fourthMethod () {

        System.out.println("Fourth method.");

    }
}