package main.java.december2026.DesignPatterns.Singleton;

public class MySingleton implements Cloneable{

    private MySingleton(){
        if (mySingleTon != null) {
            throw new IllegalStateException("Instance already created");
        }
    }

    private static final MySingleton mySingleTon = new MySingleton();

    public static MySingleton getInstance(){
        return mySingleTon;
    }

    @Override
    protected MySingleton clone() throws CloneNotSupportedException {
        return mySingleTon;
    }

    /**
     *
     * This method I have to test clone functionality of
     * this class if we will call super.clone and check into print Details
     * it will show us that these are different object
     *
     */
//        @Override
//        public MySingleton clone() throws CloneNotSupportedException {
//            return (MySingleton) super.clone();
//        }

    public void printDetails(){
//        System.out.println(this.hashCode());
        System.out.println(System.identityHashCode(this));
    }


}
