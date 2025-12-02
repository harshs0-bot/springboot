// Static Method Reference — ClassName::staticMethod
// 👉 Used when you want to call a static method of a class.
// It replaces a lambda that calls that method.public 
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Consumer;

class Printer{
    public void printmessage(String msg){
        System.out.println("Message: "+msg);
    }
}

class java32_method_references {
    public static void main(String[] args) {
        //lamdba way 
        BiFunction<Integer,Integer,Integer>maxlambda=(a,b)->Math.max(a,b);

        //method reference way
        BiFunction<Integer,Integer,Integer>maxmethodref=Math::max;

        System.out.println("Max using lambda: "+maxlambda.apply(10,20 ));
        System.out.println("Max using method reference: "+maxmethodref.apply(10, 20));

        // class printer 
        Printer pr=new Printer();

        //using lambda
        Consumer<String>c1=msg->pr.printmessage(msg);

        //using method reference
        Consumer<String>c2=pr::printmessage;
    
        c1.accept("Hello from lambda");
        c2.accept("Hello from method reference!");

    }
}
