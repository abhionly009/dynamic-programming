package main.java.december2026.DesignPatterns.Singleton;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class SingletonDemo {

    public static void main(String[] args) throws CloneNotSupportedException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {

        MySingleton mySingleton = MySingleton.getInstance();

        mySingleton.printDetails();

        MySingleton clonedSingleton = mySingleton.clone();

        clonedSingleton.printDetails();

        Constructor<MySingleton> constructor = MySingleton.class.getDeclaredConstructor();

        constructor.setAccessible(true);

        MySingleton brokenSingleton = constructor.newInstance();

        brokenSingleton.printDetails();

    }
}
