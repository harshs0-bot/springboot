// thread class and runnable interface 
class mythreads extends Thread{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println("Thread running: "+i);
            try{
                Thread.sleep(500); //pause for 0.5 seconds
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}
//runnable class
class myrun implements Runnable{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println(Thread.currentThread().getName()+" -> " +i);
        }try{
            Thread.sleep(400);
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}
//main class////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
public class java35_threads {
    public static void main(String[] args) {
        // by extending thread class
        mythreads t1=new mythreads();
        t1.start(); // starts a new thread

        // main thread continues here
        for(int i=1;i<=5;i++){
            System.out.println("Main thread: "+i);
            try{
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        //by implementing runnable interface
        Thread t=new Thread(new myrun(),"Worker-1");
        Thread t2=new Thread(new myrun(),"Worker-2");
        t.start();
        t2.start();

        //using lambda with runnable (modern java style)
        Runnable task=()->{
            for(int i=1;i<=5;i++){
                System.out.println(Thread.currentThread().getName()+" -> "+i);
                try{
                    Thread.sleep(500);
                }catch(InterruptedException e){
                    e.printStackTrace();
                }
            }
        };
        Thread t3 = new Thread(task,"Alpha");
        Thread t4=new Thread(task,"Beta");
        t3.start();
        t4.start();
    }
}
