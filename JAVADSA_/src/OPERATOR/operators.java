package OPERATOR;

public class operators {
    public static void main(String[] args) {
        int a=10,b=3;
        // ===== Arithmetic =====
        System.out.println("a + b  : " + (a + b));
        System.out.println("a - b  : " + (a - b));
        System.out.println("a * b  : " + (a * b));
        System.out.println("a / b  : " + (a / b));
        System.out.println("a % b  : " + (a % b));

        // ===== Unary =====
        int p = 5;
        System.out.println("p++    : " + (p++));   // pehle use, phir increment
        System.out.println("++p    : " + (++p));   // pehle increment, phir use
        System.out.println("p--    : " + (p--));
        System.out.println("--p    : " + (--p));
        System.out.println("-p     : " + (-p));

        // ===== Relational =====
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));
        System.out.println("a > b  : " + (a > b));
        System.out.println("a < b  : " + (a < b));
        System.out.println("a >= b : " + (a >= b));
        System.out.println("a <= b : " + (a <= b));

        // ===== Logical =====
        boolean t = true, f = false;
        System.out.println("t && f : " + (t && f));
        System.out.println("t || f : " + (t || f));
        System.out.println("!t     : " + (!t));

        // ===== Assignment =====
        int num = 10;
        num += 5;  System.out.println("+= 5   : " + num);
        num -= 3;  System.out.println("-= 3   : " + num);
        num *= 2;  System.out.println("*= 2   : " + num);
        num /= 4;  System.out.println("/= 4   : " + num);
        num %= 4;  System.out.println("%= 4   : " + num);

        // ===== Bitwise =====
        int m = 5, n = 3;   // 5 = 0101, 3 = 0011
        System.out.println("m & n  : " + (m & n));
        System.out.println("m | n  : " + (m | n));
        System.out.println("m ^ n  : " + (m ^ n));
        System.out.println("~m     : " + (~m));

        // ===== Shift =====
        System.out.println("m << 1 : " + (m << 1));
        System.out.println("m >> 1 : " + (m >> 1));

        // ===== Ternary =====
        int max = (a > b) ? a : b;
        System.out.println("Max    : " + max);
    }
}
