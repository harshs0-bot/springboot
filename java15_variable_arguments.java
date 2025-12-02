public class java15_variable_arguments {
    static int sum(int a,int b){
        return a+b;
    }
    static int sum(int a,int b,int c){
        return a+b+c;
    }
    // ruther then doing the above stuff make the below function : 
    static int sum(int x,int ...arr){
        // available as int [] arr
        int result=x;
        for(int a:arr) result+=a;
        return result;
    }
    public static void main(String[] args) {
        // System.out.println("welcome to harsh house ");
        System.out.println("the sum of 4 and 5 is : "+ sum(4,5));
        System.out.println("the sum of 1 is : "+ sum(1));
        System.out.println("the sum of 4,3 and 5 is : "+ sum(4,3,5));
    }
}
