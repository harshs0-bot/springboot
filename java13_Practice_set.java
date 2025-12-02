
public class java13_Practice_set {
    public static void main(String[] args){
        // practice p1
        float[] mark={45.5f,67.8f,78.4f,89.1f};
        float sum=0;
        for(float el:mark) sum+=el;
        System.out.println("the value  of sum is :"+sum);
        // practice p2
        float num=45.5f;
        boolean flag=false;;
        for(float el:mark){
            if(el==num)
            {
                flag=true;
                break;
            }
             
        }
        if(flag) System.out.println("value is present in array");
        else System.out.println("value is not present in array");
    }
}
