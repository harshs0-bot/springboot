public class java05_operators {
    public static void main(String[] args) {
        //types of operators in java
        // 1. arithmetic : +,-,*,/,%,++,--
        int a=6;
        int b=6%a;
        System.out.println(b);

        // 2. assignment : =,+=
        int c=2;  
        c=5;
        c+=5;
        System.out.println(c);

        // 3. comparison : ==,>=,<=,
        System.out.println(6==5);

        // 4. logical    : &&,||,!
        int d=6;
        System.out.println((6==d)&&(4==3));
        System.out.println((6==d)||(4==3));

        // 5. bitwise    : &,| 
        System.out.println(2&3);


    }
    
}
