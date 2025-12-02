// 📖 What is an Abstract Class?
// A class declared using the abstract keyword.
// It can have abstract methods (without implementation).
// It cannot be instantiated (you can’t create an object of it).
// Used when you want to provide a base class that other classes must extend.

abstract class animal{
    abstract void makesound(); //abstract function

    void eat(){
        System.out.println("animal is eating"); // concrete function
    }
}
class dog extends animal{
    void makesound(){
        System.out.println("dog barks");
    }
}

// What is an Interface?
// An interface is a contract — it tells a class what to do, but not how to do it.
// All methods inside an interface are implicitly public and abstract.
interface animal2{
    void eat();
    void makesound();
}

class dog2 implements animal2{
    public void eat(){
        System.out.println("dog eats bones");
    }
    public void makesound(){
        System.out.println("dog barks");
    }
}

public class java24_abstraction_and_interfaces {
    public static void main(String[] args) {
        animal a=new dog();
        a.makesound();
        a.eat();
        //////////////////////////////////////
        animal2 a2=new dog2();
        a.eat();
        a.makesound();
    }
}

// | Feature              | Abstract Class                     | Interface                                         |
// | -------------------- | ---------------------------------- | ------------------------------------------------- |
// | Keyword              | `abstract`                         | `interface`                                       |
// | Object Creation      | ❌ Not allowed                      | ❌ Not allowed                                     |
// | Methods              | Can have abstract + normal methods | Only abstract (and default/static in modern Java) |
// | Variables            | Can have any type                  | Always `public static final`                      |
// | Multiple Inheritance | Not supported                      | ✅ Supported                                       |
// | Usage                | When classes share a common base   | When you need a common contract                   |
