package java42_jdbc_project;

public class student {
    private int id;
    private String name;
    private int age;
    private String grade;

    public student(int id, String name, int age, String grade){
        this.id = id;
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public student(String name, int age, String grade) { // for insert
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    // Getters and setters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGrade() { return grade; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + age + " | " + grade;
    }
}
