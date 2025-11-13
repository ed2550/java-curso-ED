package m02_Fundamentals;

public class Operators {

    static void main() {

        int a = 2;
        int b = 4;

        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a / b);
        System.out.println(a * b);
        System.out.println(a % b);


        //asignation

        a = b;
        System.out.println(a + b);

        b = a;
        System.out.println(a + b);

        //

        a = 8;
        b = 8;
        boolean c = a == b;
        System.out.println(a == b);


        System.out.println(a < b);
        System.out.println(a >= b);

        // logicos


        a = 9;
        b = 15;
        System.out.println(true && true);
        System.out.println((8 < 5) && (8 < 5));

        System.out.println((8 < 5) || (8 < 5));

        System.out.println(!true);

        System.out.println((!(8 < 5) && (8 < 5)));


        //unarios


        a = 8;
        b = 6;
        System.out.println(-a);
        System.out.println(-b);
        System.out.println(++a);
        System.out.println(--a);


    }
}