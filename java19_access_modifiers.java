class employee{
    private int id;
    private String name;

    public void setName(String n){
        name=n;
    }
    public String getName(){
        return name;
    }
    public void setId(int idd){
        id=idd;
    }
    public int getId(){
        return id;
    }
}
public class java19_access_modifiers {
    public static void main(String[] args) {
        employee harsh=new employee();
        harsh.setId(23);
        harsh.setName("harsh sharma");
        System.out.println(harsh.getId());
        System.out.println(harsh.getName());
    }
}
