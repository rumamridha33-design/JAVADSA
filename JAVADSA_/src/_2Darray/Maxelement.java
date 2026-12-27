package _2Darray;

import java.util.Scanner;

public class Maxelement {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("enter your row size:");
        int r= sc.nextInt();
        System.out.println("enter your column size:");
        int c= sc.nextInt();
        int arr[][]= new  int[r][c];
        System.out.println("enter your 2d array element:");
        for (int i = 0;i <r ; i++) {
            for ( int j = 0; j < c; j++) {
                arr[i][j]=sc.nextInt();

            }
            System.out.println();

        }
        int max=arr[0][0];
        for ( int i = 0;i<r ; i++) {
            for ( int j = 0; j <c; j++) {
                if (arr[i][j]>max) {
                    max=arr[i][j];

                }

            }

        }

        System.out.println("max  element of a 2d array is: "+max);

    }
}
