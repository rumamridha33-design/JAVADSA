package INPUTOUTPUT;

import java.util.Scanner;

public class takinginput {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter value for the firstnum:");
         int firstnum =sc.nextInt();
        System.out.println("enter value for secondnum:");
        int secondnum=sc.nextInt();

         int ans=firstnum+secondnum;
        System.out.println("ans is:"+ans);
        System.out.println("enter boolean value:");
        boolean flag = sc.nextBoolean();
        System.out.println("the flag is:" + flag);

        System.out.println("enter short int  value:");
        short  shortnum = sc.nextShort();
        System.out.println("the short int valu=e is"+shortnum);
        System.out.println("enter float num:");
        float floatnum= sc.nextFloat();
        System.out.println("the float num is"+floatnum);

sc.close();
    }
}
