package Conditional;

import java.util.Scanner;
//Employee Salary and Bonus Calculator
//Write a Java program to calculate an employee's annual bonus based on their salary and years of experience.
//Conditions:
//Experience	Bonus
//Less than 1 year	No Bonus
//1–3 years	5% of annual salary
//4–6 years	10% of annual salary
//Above 6 years	15% of annual salary
//
//Additional Conditions:
//        1. If the annual salary is below ₹2,00,000, the employee is not eligible for a bonus.
//        2. If experience is negative or salary is zero/negative, display "Invalid Input".
//        3. Calculate the final salary after adding the bonus.
//Example Input:
//Enter Annual Salary: 500000
//Enter Experience: 5
//Expected Output:
//Annual Salary: 500000
//Experience: 5 Years
//Bonus: 50000
//Final Salary: 550000
public class bonuscalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int salary, experiance, bonus = 0, finalsalary;
        System.out.println("enter your salary:");
        salary = sc.nextInt();
        System.out.println("enter your experiance:");
        experiance = sc.nextInt();

        if (experiance < 0 || salary <= 0) {
            System.out.println("invalid input");
        } else if (salary < 200000) {
            System.out.println("employee is not eligible");
        } else if (experiance < 1) {
            System.out.println("no bonus");

        } else if (experiance <= 3) {
            bonus = salary * 5 / 100;
            System.out.println("bonus:" + bonus);

        } else if (experiance <= 6) {
            bonus = salary * 10 / 100;
            System.out.println("bonus:" + bonus);

        } else {
            bonus = salary * 15 / 100;
            System.out.println("bonus:" + bonus);


        }
        finalsalary = salary + bonus;
        System.out.println("final salary:" + finalsalary);

    }
}







