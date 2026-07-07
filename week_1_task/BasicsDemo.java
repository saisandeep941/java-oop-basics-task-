/**
 * BasicsDemo.java
 * Demonstrates core Java basics: loops, conditional statements, and arrays.
 */
public class BasicsDemo {

    public static void main(String[] args) {
        System.out.println("===== 1. Loops =====");
        loopExamples();

        System.out.println("\n===== 2. Conditional Statements =====");
        conditionExamples();

        System.out.println("\n===== 3. Arrays =====");
        arrayExamples();
    }

    // ---------- LOOPS ----------
    static void loopExamples() {
        // for loop: print first 5 natural numbers
        System.out.print("for loop  : ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // while loop: countdown
        System.out.print("while loop: ");
        int count = 5;
        while (count > 0) {
            System.out.print(count + " ");
            count--;
        }
        System.out.println();

        // do-while loop: runs at least once
        System.out.print("do-while  : ");
        int n = 1;
        do {
            System.out.print(n + " ");
            n++;
        } while (n <= 3);
        System.out.println();
    }

    // ---------- CONDITIONALS ----------
    static void conditionExamples() {
        int marks = 78;

        // if-else if-else ladder
        if (marks >= 90) {
            System.out.println("Grade: A+");
        } else if (marks >= 75) {
            System.out.println("Grade: A");
        } else if (marks >= 60) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: C");
        }

        // switch statement
        int day = 3;
        String dayName;
        switch (day) {
            case 1 -> dayName = "Monday";
            case 2 -> dayName = "Tuesday";
            case 3 -> dayName = "Wednesday";
            case 4 -> dayName ="Thursday";
            case 5 -> dayName = "Friday";
            case 6 -> dayName ="Saturday";
            case 7 -> dayName="Sunday";
            default -> dayName = "Unknown";
        }
        System.out.println("Day: " + dayName);
    }

    // ---------- ARRAYS ----------
    static void arrayExamples() {
        int[] numbers = {12, 45, 7, 23, 56, 9};

        // print array
        System.out.print("Array elements: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        // find max using a simple loop (no library shortcuts)
        int max = numbers[0];
        for (int num : numbers) {
            if (num > max) {
                max = num;
            }
        }
        System.out.println("Maximum value: " + max);

        // sum and average
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        double average = (double) sum / numbers.length;
        System.out.println("Sum: " + sum + ", Average: " + average);

        // 2D array example
        int[][] grid = {
                {1, 2, 3},
                {4, 5, 6}
        };
        System.out.println("2D array traversal:");
        for (int[] row : grid) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
