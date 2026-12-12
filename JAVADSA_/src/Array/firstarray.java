package Array;
//Create an array {1, 2, 3} and print all its elements.

public class firstarray {

    void printArray(int arr[], int size) {
        for (int i = 0; i < size; i++) {
            System.out.println(arr[i]);   // print each element
        }
    }

    public static void main(String[] args) {
        int a[] = {1, 2, 3};                    // create array
        firstarray  sc = new firstarray ();     // create object
        sc.printArray(a, 3);                    // call method
        System.out.println("everything is fine");
    }
}
