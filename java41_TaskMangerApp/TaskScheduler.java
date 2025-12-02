package java41_TaskMangerApp;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class TaskScheduler {
    private final ScheduledExecutorService scheduler=Executors.newScheduledThreadPool(2);

    public void ScheduleTask(Task task){
        System.out.println("Scheduled task: "+task.getTitle()+"(in "+task.getDelaySeconds()+"s)");
        scheduler.schedule(()->{
            System.out.println("\n Reminder: "+task.getTitle());
            task.markCompleted();
        },task.getDelaySeconds(),TimeUnit.SECONDS);
    }
    public void shutdown(){
        scheduler.shutdown();
        System.out.println("Scheduler stopped.");
    }
}
