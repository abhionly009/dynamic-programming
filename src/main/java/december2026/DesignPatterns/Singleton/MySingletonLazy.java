package main.java.december2026.DesignPatterns.Singleton;

public class MySingletonLazy implements Cloneable {

    private static volatile MySingletonLazy INSTANCE;

    private MySingletonLazy(){

        if (INSTANCE != null){
            throw new IllegalStateException("Already created");
        }
    }

    public static MySingletonLazy getInstance(){
        if (INSTANCE == null){
            synchronized (MySingletonLazy.class){
                if (INSTANCE == null){
                    INSTANCE = new MySingletonLazy();
                }
            }
        }
        return INSTANCE;
    }

    @Override
    protected MySingletonLazy clone() throws CloneNotSupportedException{
        return INSTANCE;
    }

    public void printDetails(){
        System.out.println(System.identityHashCode(this));
    }

}
