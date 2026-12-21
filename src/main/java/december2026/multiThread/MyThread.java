package main.java.december2026.multiThread;

public class MyThread extends Thread {

    @Override
    public void run(){
            System.out.println(Thread.currentThread().getName() +  Thread.currentThread().getState()+ " " +" Is Executing...");
    }



}
