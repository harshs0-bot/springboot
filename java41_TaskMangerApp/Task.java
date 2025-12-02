package java41_TaskMangerApp;

public class Task {
    private final String title;
    private final int delaySeconds; //reminder time 
    private boolean completed=false;

    public Task(String title,int delaySeconds){
        this.title=title;
        this.delaySeconds=delaySeconds;
    }

    public String getTitle(){
        return title;
    }
    public int getDelaySeconds(){
        return delaySeconds;
    }
    public boolean isCompleted() {
        return completed;
    }
    public void markCompleted() {
        this.completed = true;
    }

    public String toString() {
        return "[Task] " + title +
               " | Reminder in " + delaySeconds + "s" +
               " | Status: " + (completed ? "✅ Completed" : "⏳ Pending");
    }
}
