package main.java.december2026.multiThread;

public class MyThreadDemo {

    public static void main(String[] args) throws InterruptedException {

        MyThread t1 = new MyThread();
//
//        System.out.println("Before start");
//        System.out.println("Is thread alive "+t1.isAlive());
//        System.out.println("State of " +t1  + " "+t1.getState());

        t1.start();
//
//        System.out.println("After start");
//        System.out.println("Is thread alive "+t1.isAlive());
//        System.out.println("State of " +t1  + " "+t1.getState());
//        t1.join();
//
//        System.out.println("After completion");
//        System.out.println("Is thread alive "+t1.isAlive());
//        System.out.println("State of " +t1  + " "+t1.getState());


        MyRunnable runnable = new MyRunnable();
        Thread t2 = new Thread(runnable);

        t2.start();


    }
}
