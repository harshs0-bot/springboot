class employee{
    private int id;
    private String name;

    public employee(){
        id=1;
        name="harsh sharma";
    }
    public employee(int i,String n){
        id=i;
        name=n;
    }

    public void setName(String n) {name=n;}
    public String getName()       {return name;}
    public void setId(int idd)    {id=idd;}
    public int getId()            {return id;}
}

public class java20_constructors {
    public static void main(String[] args) {
        employee ep=new employee();
        // ep.setId(23);
        // ep.setName("harshisgood");
        System.out.println(ep.getId());
        System.out.println(ep.getName());
        employee ep2=new employee(2,"hello");
        System.out.println(ep2.getId());
        System.out.println(ep2.getName());
    }
}
