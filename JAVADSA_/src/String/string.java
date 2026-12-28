package String;

public class string {
    public static void main(String[] args) {
        String a ="java"; //string literal
        String b="java"; // string literal
        String c= new String("java"); //new keyword
        String d= new String("java"); // new keyword
        System.out.println("a==b:"+(a == b));
        System.out.println("a==c:"+(a==c));
        System.out.println("c==d:"+(c==d));
        String e = c.intern();             // pool wala object
        System.out.println("a == e : " + (a == e));
        String s="Hello World";
        System.out.println(s.length());            // 11
        System.out.println(s.charAt(1));           // e
        System.out.println(s.toLowerCase());       // hello world
        System.out.println(s.substring(6));        // World
        System.out.println(s.substring(0, 5));     // Hello
        System.out.println(s.indexOf('o'));        // 4
        System.out.println(s.lastIndexOf('o'));    // 7
        System.out.println(s.contains("World"));   // true
        System.out.println(s.startsWith("He"));    // true
        System.out.println(s.endsWith("ld"));      // true
        System.out.println(s.replace('l', 'x'));   // Hexxo Worxd
        System.out.println(s.trim());              // Hello World
        System.out.println(s.isEmpty());           // false
        System.out.println(s.concat("!"));         // Hello World!
    }


    }

