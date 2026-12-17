package datatypes;

public class datatypes {

    public static void main(String []args){
        //=====primitive data types========
        //numeric datatypes - short , byte , int, long......
        byte  num1= 127;
        System.out.println(num1);
         int num2= 50000000;
         System.out.println(num2) ;
         short num3=32567;
         System.out.println(num3) ;
         long num4= 234555788;
         System.out.println(num4);
         //non numeric datatypes........

         //char boolean
         char firstcharacter='a';
         System.out.println( "my firstcharacter is:"+(firstcharacter+2));
         boolean  eligebiletovote= true;
         System.out.println("vote is elegble:"+true );


         //==== nonprimitive datatype========//
        //string array

        String name="Ruma";
        int []arr={1,2,3};
        System.out.println("String:"+name);
        System.out.println("length:"+arr.length);
        System.out.println("array:"+arr[0]+arr[1]+arr[2]);


        // ===== Type Casting =====
        // Widening (automatic) //implicit
        int x=10;
        double y= x;
        System.out.println("implicit:"+y);
        // Narrowing (manual)// explicit
        double d2=9.78;
        int d3= (int) d2;
        System.out.println("explictly:"+d3);
        //===== Wrapper Classes =====
        int num = 10;   // autoboxing
        int n = num;        // unboxing
        System.out.println("Wrapper  : " + num + " " + n);

    }

}
