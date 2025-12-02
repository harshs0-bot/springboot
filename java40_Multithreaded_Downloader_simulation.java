import java.util.*;
import java.util.concurrent.*;

class filedownloader implements Callable<String>{
    private final int partnumber;

    public filedownloader(int partnumber){
        this.partnumber=partnumber;
    }

    public String call() throws Exception{
        System.out.println(Thread.currentThread().getName()+" starting downloading part "+partnumber);

        // simulating download time 
        Thread.sleep(1000+(int)(Math.random()*1000));

        System.out.println(Thread.currentThread().getName()+" finished downloading part "+partnumber);
        return "Part "+partnumber+" data";
    }
}

public class java40_Multithreaded_Downloader_simulation {
    public static void main(String[] args) {
        int totalparts=10;
        ExecutorService executors=Executors.newFixedThreadPool(3);
        List<Future<String>>futures=new ArrayList<>();

        System.out.println("Download started");

        for(int i=1;i<=totalparts;i++){
            futures.add(executors.submit(new filedownloader(i)));
        }

        for(Future<String>future:futures){
            String data="";
            try{
                data=future.get();
            }catch(InterruptedException | ExecutionException e){}
           
            System.out.println("Merged "+data);
        }
        System.out.println("Download completed");
        executors.shutdown();

    }
}
