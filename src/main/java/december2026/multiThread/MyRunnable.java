package main.java.december2026.multiThread;

public class MyRunnable implements Runnable{
    @Override
    public void run() {

        Thread.currentThread().setName("Worker -2");
        for (int i =0;i<100;i++){
            System.out.println("Thread 1 "+i);
            try {
                Thread.currentThread().sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println(Thread.currentThread().getName() + " is in state " + Thread.currentThread().getState());
    }
}
