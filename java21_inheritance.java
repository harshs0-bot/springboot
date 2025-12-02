class base{
    int x;
    public int getX(){return x;}
    public void setX(int x){this.x=x;}
    public void printme(){
        System.out.println("I am a base class function");
    }
}
class derived extends base{
    int y;
    public int getY(){return y;}
    public void setY(int y){this.y=y;}

    public void printme(){
        System.out.println("i am a derived class function"); // method overriding
    }
}
public class java21_inheritance {
    public static void main(String[] args) {
        base b=new base();
        b.setX(4);
        System.out.println(b.getX());

        derived d=new derived();
        d.setX(5);
        System.out.println(d.getX());
        d.printme();
    }
}
