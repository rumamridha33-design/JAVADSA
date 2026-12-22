package method;

public class method {
    // a method that return nothing
    static void greet(String name) {
        System.out.println("hello "+name);
    }
    // a method that return value
    static  int  add(int a,int b){
        return  a+b;
    }
    public static void main(String[] args) {
        greet("rahul");//method call
        int result=add(5,3);
        System.out.println(result);// method call,value cames back

    }
}
