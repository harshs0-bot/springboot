import java.util.Scanner;
//conditions : if-else | switch 
public class java08_conditions 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter your age : ");
        int age=sc.nextInt();
        // sc.nextLine();
        if(age>=18)
        {
            System.out.println("yes you are an adult");
        }
        else if(age<1)
        {
            System.out.println("you are not even born yet");
        }
        else
        {
            System.out.println("no you are a kid");
        }

        // switch statements
        System.out.println("Enter your fav number : ");
        int fav=sc.nextInt();

        switch (fav) {
            case 1:
                System.out.println("this is the first number");
                break;

            case 2:
                System.out.println("this is the second number");
                break;

            case 7:
                System.out.println("this is your favourite number");
                break;
        
            default:
                System.out.println("this is the default statement");
                break;
        }

        sc.close();
    }
}
