public class java11_methods {
    static void fun() //🔴without parameters
    {
        System.out.println("hello everyone i am new function");
    }

    static void parafun(String fname) //🔴with parameters
    {
        System.out.println("hello "+fname);
    }

    static int summ(int x,int y) //🔴with return values
    {
        return(x+y);
    }
    public static void main(String[] args){
        fun();
        parafun("harsh");
        System.out.println(summ(10, 20));
    }
}
