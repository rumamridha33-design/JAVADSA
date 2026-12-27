package _2Darray;

import java.util.Scanner;

public class rowsum{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int sum=0;
        System.out.println("enter your row size:");
        int r= sc.nextInt();
        System.out.println("enter your column size:");
        int c=sc.nextInt();
        int arr[][]=new  int[r][c];

        System.out.println("enter your 2d array elements:");
        for ( int i = 0; i < r; i++) {
            for ( int j = 0; j <c; j++) {
                arr[i][j]=sc.nextInt();
            }
            System.out.println();

        }
        for (  int i = 0; i <r; i++) {
            for ( int j=0;j<c;j++){
                sum+=arr[i][j];
            }

        }
        System.out.println("sum of the 2d array:"+sum);
    }
}
