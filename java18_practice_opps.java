class Employee{ // practice 1
    int salary;
    String name;

    public int getSalary(){
        return salary;
    }
    public String getName(){
        return name;
    }
    public void setName(String n){
        name=n;
    }
}

class cellphone{ //practice 2
    public void ring(){
        System.out.println("ringing...");
    }
    public void vibrate(){
        System.out.println("vibrating...");
    }
    public void callfriend(){
        System.out.println("calling friend...");
    }
}

class square{// practice 3
    int side;
    public int area(){
        return side*side;
    }
    public int perimeter(){
        return 4*side;
    }
}

class tommy{// practice  5 (4 skipping as its same like 3)
    public void hit(){
        System.out.println("Hitting the enemy");
    }
    public void run(){
        System.out.println("Running from the enemy");
    }
    public void fire(){
        System.out.println("Firing the enemy");
    }
}

public class java18_practice_opps {
    public static void main(String[] args) {
        Employee harsh=new Employee();//p1
        harsh.setName("harsh sharma");
        System.out.println(harsh.getName());
        harsh.salary=455;
        System.out.println(harsh.getSalary());

        cellphone iphone=new cellphone();//p2
        iphone.callfriend();
        iphone.ring();
        iphone.vibrate();

        square sq=new square();//p3
        sq.side=3;
        System.out.println(sq.area());
        System.out.println(sq.perimeter());

        tommy t=new tommy();//p5
        t.hit();
        t.run();
        t.fire();
    }
}
