package Conditional;

import java.util.Scanner;

public class conditional {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter your marks:");
        int marks= sc.nextInt();
        // ===== if =====
        if (marks >= 33) {
            System.out.println("if: Pass");
        }

        // ===== if-else =====
        if (marks >= 33) {
            System.out.println("if-else: Pass");
        } else {
            System.out.println("if-else: Fail");
        }

        // ===== if-else if-else =====
        if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 75) {
            System.out.println("Grade: B");
        } else if (marks >= 50) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: D");
        }

        // ===== Nested if =====
        if (marks >= 33) {
            if (marks >= 75) {
                System.out.println("Nested: Pass with distinction");
            } else {
                System.out.println("Nested: Simple pass");
            }
        }

        // ===== switch =====
        System.out.println("enter day number (1-3):");
        int day = sc.nextInt();

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            default:
                System.out.println("Invalid day");
        }

        //=========ternary operator============\\
        String result=(marks>=33)?"pass":"fail";
        System.out.println(result);

    }
}
