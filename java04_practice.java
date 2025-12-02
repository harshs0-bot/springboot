import java.util.Scanner;

public class java04_practice {
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        System.out.println("Enter marks of student in subject 1");
        float a=sc.nextFloat();
        System.out.println("Enter marks of student in subject 2");
        float b=sc.nextFloat();
        System.out.println("Enter marks of student in subject 3");
        float c=sc.nextFloat();
        System.out.println("Enter marks of student in subject 4");
        float d=sc.nextFloat();
        System.out.println("Enter marks of student in subject 5");
        float e=sc.nextFloat();

        float percent=(a+b+c+d+e)/5f;
        System.out.println("Percentage of student is "+percent+"%");

        sc.close();
    }
}
