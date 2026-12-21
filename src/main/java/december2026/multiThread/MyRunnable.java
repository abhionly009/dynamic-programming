package main.java.december2026.multiThread;

public class MyRunnable implements Runnable{
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " is in state " + Thread.currentThread().getState());
    }
}
