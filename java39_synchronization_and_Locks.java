// synchronization:
// It locks the object’s monitor so that only one thread can enter that method/block at a time.

// You can use the synchronized keyword to make that method thread-safe.

// You can synchronize:
// 1. A method → public synchronized void method()->

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Counter{
    private int count=0;
    public synchronized void increment(){
        count++;
    }
    public int getcount(){
        return count;
    }
}

//2. A block → synchronized(this) { ... }
class printer{
    void printdoc(String docname){
        synchronized(this){
            for(int i=1;i<=3;i++){
                System.out.println(Thread.currentThread().getName()+" printing "+docname+" page "+i);
                try{
                    Thread.sleep(500);
                }catch(InterruptedException e){}
            }
        }
    }
}

// Locks : advanced replacement for synchronized keyword
// Java also gives you explicit locks from java.util.concurrent.locks.
// Example with ReentrantLock:
class counterr{
    private int count=0;
    private final Lock lockk= new ReentrantLock();
    public void increment(){
        lockk.lock();
        try{
            count++;
        }finally{
            lockk.unlock();
        }
    }
    public int getcount(){
        return count;
    }
}

// real example with bank account
class BankAccount {
    private int balance = 1000;
    private final Lock locked = new ReentrantLock();

    public void withdraw(int amount) {
        locked.lock();
        try {
            if (balance >= amount) {
                System.out.println(Thread.currentThread().getName() + " is withdrawing " + amount);
                balance -= amount;
                System.out.println("Remaining balance: " + balance);
            } else {
                System.out.println(Thread.currentThread().getName() + " insufficient balance");
            }
        } finally {
            locked.unlock();
        }
    }
    public int getbalance(){
        return balance;
    }
}


// main class///////////////////////////////////////////////////////////////////////////////////////////
public class java39_synchronization_and_Locks {
    public static void main(String[] args) {
        // class counter 
        Counter c=new Counter();
        Thread t1=new Thread(()->{
            for(int i=0;i<1000;i++) c.increment();
        });
        Thread t2=new Thread(()->{
            for(int i=0;i<1000;i++)c.increment();
        });
        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
        }catch(Exception e){
            e.printStackTrace();
        }

        System.out.println("Count: "+c.getcount());

        // bank account example 
        BankAccount account =new BankAccount();
        Thread t7=new Thread(()->{
            account.withdraw(700);
        },"user-1");

        Thread t8=new Thread(()->{
            account.withdraw(500);
        },"user-2");

        t7.start();
        t8.start();
        try{
            t7.join();
            t8.join();
        }catch(Exception e){
            e.printStackTrace();
        }
        System.out.println("Final balance: "+account.getbalance());
    }
}
