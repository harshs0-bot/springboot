import java.util.Scanner;

public class java03_userinput {
    public static void main(String[] args) {
        System.out.println("taking input from user :-> ");
        Scanner sc = new Scanner(System.in);
        // checking if entered value is integer or not
        // boolean b1= sc.hasNextInt();
        // System.out.println(b1);

        
        System.out.println("Enter your name : ");
        // String str=sc.next();
        String str = sc.nextLine();
        System.out.println(str);

        System.out.println("enter your age : ");
        int a = sc.nextInt();
        System.out.println(a);

        System.out.println("Enter your 12th percentage : ");
        float b = sc.nextFloat();
        System.out.println(b);

        sc.close();
    }

}
