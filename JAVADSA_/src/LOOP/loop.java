package LOOP;

public class loop {
    public static void main(String[] args) {
        //forloop- when u know  how many times loop will execute
        System.out.println("--- for loop ---");
        for (int i = 1; i <= 5; i++) {
            System.out.println("i:" + i);
        }
        //while loop: repeats as long as the condition is true
        System.out.println("--- while loop ---");
        int n = 1;
        while (n <= 5) {
            System.out.println("n = " + n);
        }
        // 3. do-while loop: always runs at least once
        System.out.println("--- do-while loop ---");
        int  k=10;
        do{
            System.out.println("k= :"+k);
            k++;
        }while (k<=5);

        // 4. for-each loop: visits every element of an array or list
        System.out.println("--- for-each loop ---");
        int[] marks = {70, 85, 90};
        for (int m : marks) {
            System.out.println("mark = " + m);
        }
        // 5. nested loop: a loop inside a loop (patterns)
        System.out.println("--- nested loop ---");
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 6. break and continue
        System.out.println("--- break / continue ---");
        for (int i = 1; i <= 10; i++) {
            if (i == 3) continue;   // skip 3
            if (i == 6) break;      // stop the loop at 6
            System.out.println("i = " + i);
        }
    }
}