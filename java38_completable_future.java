
// A CompletableFuture:
// Runs tasks asynchronously
// Lets you chain multiple operations
// Doesn’t block unless you call .get()
// Works even without a custom thread pool (by default uses ForkJoinPool)
import java.util.concurrent.*;;

public class java38_completable_future {
    public static void main(String[] args) {
        // example 1 : normally running some task without returning
        // anything/////////////////////////////
        CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
            System.out.println(Thread.currentThread().getName() + " Task started...");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(Thread.currentThread().getName() + " Task finished...");
        });
        System.out.println("Main Thread doing something else..");
        try {
            future.get();// waiting for async task to finish
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        System.out.println("Main Thread ends here");

        // example 2 : returning a value with supplyasync
        // function///////////////////////////////////////
        CompletableFuture<Integer> fut = CompletableFuture.supplyAsync(() -> {
            System.out.println(Thread.currentThread().getName() + " Calculating...");
            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return 10 * 2;
        });
        System.out.println("Main Thread continues...");
        int result = 0;
        try {
            result = fut.get();
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        System.out.println("Result: " + result);

        // example 3 : chaining
        // (thenapply/thenaccept)///////////////////////////////////////////////
        CompletableFuture.supplyAsync(() -> {
            System.out.println("Fetching Data...");
            return 50;

        }).thenApply(data -> {
            System.out.println("Processing the data");
            return data * 2;
        }).thenAccept(result2 -> {
            System.out.println("Final result: " + result2);
        });

        System.out.println("Main thread not blocked ");
        try {
            Thread.sleep(500);
        } catch (Exception e) {
        }

        // example 4 : combining
        // futures////////////////////////////////////////////////////////////////
        CompletableFuture<Integer> f1 = CompletableFuture.supplyAsync(() -> 10);
        CompletableFuture<Integer> f2 = CompletableFuture.supplyAsync(() -> 20);

        CompletableFuture<Integer> combined = f1.thenCombine(f2, (a, b) -> a + b);

        try{
            System.out.println("Sum = " + combined.get());
        }catch(Exception e){}

    }
}
