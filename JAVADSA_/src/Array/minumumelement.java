package Array;

import java.util.Scanner;

public class minumumelement {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter your array size:");

        int n=sc.nextInt();
        int arr[]= new int[n];

        System.out.println("enter your arrays element:");
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        int min=arr[0];
//1,2,3
        for (int i = 0; i <n ; i++) {
            if (arr[i]<min){
                min=arr[i];
            }

        }
        System.out.println("mimimum elements:"+min);

    }
}
