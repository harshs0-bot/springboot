// super keywords . constructor working -> base->derived....
class base{
    public int x;
    public void setX(int x){this.x=x;}
    public int getX(){return x;}

    base(){
        System.out.println("I am a base constructor");
    }
    base(int a){
        System.out.println("I am an overloaded base class constructor with value of a as :"+a);
    }
}
class derived extends base{
    int y;
    public void setY(int y){this.y=y;}
    public int getY(){return y;}

    derived(){
        super(0);
        System.out.println("I am a derived class constructor");
    }
    derived(int a,int b){
        super(a);
        System.out.println("I am an overloaded consturctor of derived with a and b as : "+ a+" "+b);
    }
}
class childofderived extends derived{
    childofderived(){
        System.out.println("I am a child of derived class");
    }
    childofderived(int a,int b,int c){
        super(a,b);
        System.out.println("I am a overloaded consturctor of childofderived with value of c as :"+c);
    }
}

public class java22_constructors_in_inheritance {
    public static void main(String[] args) {
        // base b=new base();
        // derived d=new derived();
        // derived d1=new derived(13,6);

        // childofderived cd=new childofderived();
        childofderived cd=new childofderived(1,2,3);
    }
}
