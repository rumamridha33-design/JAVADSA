package Conditional;

import java.util.Scanner;
//ATM Withdrawal System
//Write a Java program to simulate a simple ATM withdrawal system.
//
//        Conditions:
//        1. Ask the user to enter their account balance.
//        2. Ask the user to enter the withdrawal amount.
//        3. If the withdrawal amount is less than or equal to zero, display "Invalid Amount".
//        4. If the withdrawal amount is greater than the account balance, display "Insufficient Balance".
//        5. If the withdrawal amount is a multiple of 100, allow the withdrawal.
//        6. Otherwise, display "Please enter an amount in multiples of 100".
//        7. After successful withdrawal, display the remaining balance.



public class atmwithjdrawalSystem {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        int remaining_amount;
        System.out.println("enter your your account balance");
        int  balance= sc.nextInt();
        System.out.println("enter your  withdrwal ammount");
        int amount= sc.nextInt();
        if (amount<0||amount==0){
            System.out.println("invalid ammount");
        } else if (amount>balance) {
            System.out.println("insufficient balance");
            
        } else if (amount % 100 == 0) {
            System.out.println("withdraw allowed");
            remaining_amount=balance-amount;
            System.out.println("the remaining amount is:"+remaining_amount);
        } else{
            System.out.println("Please enter an amount in multiples of 100");
        }


    }
}
