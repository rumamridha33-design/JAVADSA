package Array;

import java.util.Scanner;
//maximum element in the array
public class MAXelement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int max=0;
        System.out.println("enter your array length:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println(" enter tour array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

            for (int i = 0; i < n; i++) {
                if (arr[i] >max) {
                    max = arr[i];
                }



            }
        System.out.println("maximum element:"+max);

    }
}
