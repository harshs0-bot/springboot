import java.util.Scanner;
public class java09_loops {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number :");
        int a=sc.nextInt();
        int i=0;
        while(i<a)
        {
            System.out.println("while loop running for "+a +" times");
            i++;
        }
        for(int j=0;j<a;j++)
        {
            if(j==1)
            {
                break; // break
            }
            if(j==2)
            {
                continue; // continue
            }
            System.out.println("for loop running here");
        }

        String[] bikes={"n160","n250","bullet350","xtreme125"};
        System.out.println("Running for each loop :");
        for(String k:bikes)
        {
            System.out.println(k);
        }
        sc.close();
    }
}
