class box<t>{
    private t value;
    public void set(t value){
        this.value=value;
    }
    public t get(){
        return value;
    }
}

// you can also make a method generic (without making the whole class generic
class printer{
    public <t> void printarr(t[] array){
        for(t item:array) System.out.println(item);
    }
}

// Bounded Type Parameters
// Sometimes, you want to restrict what kind of types can be passed.

class data<t extends Number>{
    private t num;

    public data(t num){
        this.num=num;
    }
    public double square(){
        return num.doubleValue()*num.doubleValue();
    }
}
// multiple type parameters
// you can use more than one generic type
class pair<k,v>{
    private k key;
    private v value;

    public pair(k key, v value){
        this.key=key;
        this.value=value;
    }
    public k getkey(){return key;}
    public v getvalue(){return value;}
}
/////////////////////////////////////////////////////////////
/////////////////////////////////////////////////////////////
public class java28_Generics_class {
    public static void main(String[] args) {
        //class box
        box<Integer> bo=new box<>();
        bo.set(10);
        System.out.println(bo.get());

        box<String> bo2=new box<>();
        bo2.set("Harsh");
        System.out.println(bo2.get());

        //class printer
        printer p=new printer();
        Integer[] intarr={1,2,3};
        String[] strarr={"A","B","C"};

        p.printarr(intarr);
        p.printarr(strarr);

        //class data
        data<Integer>d1=new data<>(5);
        System.out.println(d1.square());
        // data<String>d2=new data<>("hello"); this won't run as
        // T extends Number means T can be Integer, Double, Float, etc.

        // class pair
        pair<String,Integer> stu=new pair<>("Harsh",101);
        System.out.println(stu.getkey()+"  :  "+stu.getvalue());

    }
}
