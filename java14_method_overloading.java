public class java14_method_overloading {
    static void tell_joke(){
        System.out.println("i invented a new word : "  + "plagraism");
    }
    // static void change(int a){
    //     a=89;
    // }
    // static void change2(int [] arr){
    //     arr[0]=89;
    // }



    static void foo(){
        System.out.println("Good morning broh!");
    }
    static void foo(int a){
        System.out.println("good morning " + a + " broh");
    }

    public static void main(String[] args) {
        //tell_joke();
        
        // case 1 :changing the integer
        // int x=45;
        // change(x);
        // System.out.println("the value of x after running change is " + x);

        // case 2 : changing the array
        // int[] marks={52,34,23,67,89};
        // change2(marks);
        // System.out.println("the value of arr[0] after running change2 is " + marks[0]);

        // method overloading
        foo();
        foo(3456);

    }
}
