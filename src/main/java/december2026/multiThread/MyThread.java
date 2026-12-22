package main.java.december2026.multiThread;

public class MyThread extends Thread {

    @Override
    public void run(){
        Thread.currentThread().setName("Worker -1 ");

        for(int i=0;i<50;i++){
            System.out.println(i);
            try {
                Thread.currentThread().sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
            System.out.println(Thread.currentThread().getName() +  Thread.currentThread().getState()+ " " +" Is Executing...");
    }



}
