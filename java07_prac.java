import java.util.Scanner;
public class java07_prac {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        // task 1
        System.out.println("enter your name : ");
        String a=sc.nextLine();
        a=a.toLowerCase();
        System.out.println("name is lower case is : "+a);

        // task 2
        System.out.println("enter any text now : ");
        String b=sc.nextLine();
        b=b.replace(" ","_");
        System.out.println("text after replacing is : "+b);

        // task 3 is normal skipping it 
        // task 4 
        System.out.println("enter a string with double and triple spaces : ");
        String c=sc.nextLine();
        System.out.println(c.indexOf("  "));
        System.out.println(c.indexOf("   "));
        System.out.println();
        sc.close();
    }
}
