package Array;

import java.util.Scanner;

public class _1darray    {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.println("how many element :");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("enter your arrays element:");
        for (int i=0;i<n;i++) {
            arr[i] = sc.nextInt();
        }
        for (int x:arr) {
            System.out.println("array elements are: "+arr[x]);

        }
    }


}
