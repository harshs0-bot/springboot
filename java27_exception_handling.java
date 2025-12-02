    //             Object
    //                |
    //             Throwable
    //       ┌──────────┴──────────┐
    //    Exception            Error
// Error: Serious issues (like OutOfMemoryError, StackOverflowError) → can’t recover easily.
// Exception: Something you can handle (like divide by zero, file not found, etc.)



public class java27_exception_handling {
    public static void main(String[] args) {
        // int a=10;
        // int b=0;
        // int res=a/b;
        // System.out.println(res); this will give error

        try{
            int a=5/0;
        }catch(ArithmeticException e){
            System.out.println("Cannot divide by zero!");
        }
        System.out.println("Program continues");

        try{
            int[]arr={1,2,3};
            System.out.println(arr[5]);
        }catch(ArithmeticException e){
            System.out.println("math error!");
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array out of index!");
        }catch(Exception e){
            System.out.println("Some other error!");
        }
        // the finally block!!
        try{
            int c=10/0;
        }catch(ArithmeticException e){
            System.out.println("Exception caugth!");
        }finally{
            System.out.println("This will always run");
        }
        // throw : to manually throw an error
        int age=17;
        if(age<18){
            throw new ArithmeticException("Not eligible to vote");
        }else{
            System.out.println("you can vote!");
        }
    }
}
