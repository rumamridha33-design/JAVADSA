package String;

import java.util.Scanner;

public class palindrom {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter a word:");
        String word=sc.next();
        String rev="";
        for (int i = word.length()-1; i >=0 ; i--) {
            rev= rev+word.charAt(i);

        }
        if(word.equals(rev)){
            System.out.println("palindrom");
        }else {
            System.out.println("not a palindrom ");
        }

    }
}
