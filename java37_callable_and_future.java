// This is where threads become even smarter, because unlike Runnable, 
// you can return a value and catch exceptions from a thread.
// import java.util.*;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class mycallable implements Callable<Integer>{
    private int num;
    mycallable(int num){
        this.num=num;
    }
    public Integer call() throws Exception{
        System.out.println(Thread.currentThread().getName()+" calculating sqaure of "+num);
        Thread.sleep(500);
        return num*num;
    }

}
public class java37_callable_and_future {
    public static void main(String[] args) {
        ExecutorService executor=Executors.newFixedThreadPool(2);

        //submitting a callabe task
        try{
        Future<Integer> fut1=executor.submit(new mycallable(5));
        Future<Integer> fut2=executor.submit(new mycallable(10));

        System.out.println("Doing some other work in the main thread");
        //gets results
        int res1=fut1.get();
        int res2=fut2.get();

        System.out.println("Result1 : "+res1);
        System.out.println("Result2 : "+res2);
        }catch(InterruptedException | ExecutionException e){
            e.printStackTrace();
        }finally{
            executor.shutdown(); //always shutdown executor
        }
    }
}
