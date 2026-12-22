package Array;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter your array length");
        int n= sc.nextInt();
        System.out.println("enter your target element:");
        int target= sc.nextInt();
        System.out.println("enter your  array elements");
        int arr[]= new  int[n];
        for (int i = 0; i <n ; i++) {
             arr[i]=sc.nextInt();
        }
        for (int i = 0; i < n-1; i++) {
            if (target==arr[i]){
                System.out.println("target found");
                System.out.println("found target at index:"+ i);
            }

        }
    }

}
