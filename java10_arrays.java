import java.util.Scanner;
public class java10_arrays {
    public static void main(String[] args){
        // String[] cars={"maruti","fortuner","tata"};
        // System.out.println(cars[0]);
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("Enter the size of array : ");
        n=sc.nextInt();
        int[] num=new int[n];

        System.out.println("Enter values in array : ");
        for(int i=0;i<n;i++) num[i]=sc.nextInt();

        System.out.println("Array is : ");
        for(int i=0;i<n;i++) System.out.println(num[i]);
        sc.close();
    
    }
}
