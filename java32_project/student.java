package java32_project;

public class student {
    private int rollno;
    private String name;
    private double marks;

    public student(int rollno,String name,double marks){
        this.rollno=rollno;
        this.name=name;
        this.marks=marks;
    }
    public int getRollno(){
        return rollno;
    }
    public String getName(){
        return name;
    }
    public double getMarks(){
        return marks;
    }
    public String toString(){
        return rollno+" - "+name+" : "+marks;
    }
}
