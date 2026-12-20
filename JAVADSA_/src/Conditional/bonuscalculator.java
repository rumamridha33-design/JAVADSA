package Conditional;

import java.util.Scanner;
// 1 low  years no bonys
//1-3 years 5%of anoual salary//4-6year 10%//abovev6% 15% // calculate the salary after adding the bonus
//if experiance  is negative or salary is zero/ negative  display invalid input
public class bonuscalculator {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int salary,experiance,bonus = 0,finalsalary;
        System.out.println("enter your salary:");
        salary=sc.nextInt();
        System.out.println("enter your experiance:");
        experiance=sc.nextInt();

        if(experiance<0||salary<=0) {
            System.out.println("invalid input");
        }
       else if (salary<200000){
            System.out.println("employee is not eligible");
        }

        else if (experiance<1){
            System.out.println("no bonus");

        } else if (experiance<=3){
            bonus=salary*5/100;
            System.out.println("bonus:"+bonus);

        } else if(experiance<=6){bonus= salary*10/100;
            System.out.println("bonus:"+bonus);

        } else {
            bonus=salary*15/100;
            System.out.println("bonus:"+bonus);


        }
        finalsalary=salary+bonus;
        System.out.println("final salary:"+finalsalary);

    }

}








