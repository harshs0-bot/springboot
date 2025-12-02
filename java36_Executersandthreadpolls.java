import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
class mytask implements Runnable{
    private String name;

    mytask(String name){
        this.name=name;
    }
    public void run(){
        System.out.println(Thread.currentThread().getName()+" executing->"+name);
        try{
            Thread.sleep(5000);

        }catch(InterruptedException e){
            e.printStackTrace();;
        }
        System.out.println(Thread.currentThread().getName()+" finished->"+name);
    }
}
public class java36_Executersandthreadpolls {
    public static void main(String[] args) {
        // create a thread pool of 3 threads
        ExecutorService executor=Executors.newFixedThreadPool(3);
        
        // submit 5 tasks
        for(int i=1;i<=5;i++){
            executor.submit(new mytask("Task-"+i));
        }

        // shut down the executor gracefully
        executor.shutdown();
    }
}
