package method;

public class callbyvalue {
    static  void swap(int a,int b){
        int temp=a;
        a=b;
        b=temp;
        System.out.println("inside output:"+a+" "+b);
    }
    public static void main(String[] args) {
        int x=10;
        int y=20;
        swap(x,y);
        System.out.println("outside output:"+x+" "+y);


    }
}
