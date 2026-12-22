package main.java.december2026.DesignPatterns.Singleton;

public class LazySingletonDemo {

    public static void main(String[] args) {


        Runnable task = () -> {
            MySingletonLazy instance = MySingletonLazy.getInstance();

            System.out.println(
                    Thread.currentThread().getName()
                            + " : "
                            + System.identityHashCode(instance)
            );
        };


        Thread t1 = new Thread(task, "Thread -1");
        Thread t2 = new Thread(task, "Thread -2");

        t1.start();
        t2.start();
    }
}
