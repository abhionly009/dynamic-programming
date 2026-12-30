package main.java.december2026.collections;

import java.util.HashMap;
import java.util.Map;

public class HashMapInDeep {

    public static void withString(){
        Map<String,Integer> map = new HashMap<>();
        String key = "java";
        map.put(key,10);
        key = key+"welcome";
        System.out.println("New Key "+key);
        Integer integer = map.get(key);
        map.entrySet().stream().forEach(System.out::println);
        System.out.println("Value from map using new key "+integer);
    }


    public static void withInteger(){
        Map<Integer,Integer> data = new HashMap<>();
        int key = 101;
        data.put(key,2000);
        key = 102;
        System.out.println( "New Key" + key);
        System.out.println(data);
        System.out.println("Value from map using new key "+data.get(key));
    }


    public static void WithMutable(){
        Map<Product,Integer> map = new HashMap<>();

        Product product = new Product(101,"Laptop");

        map.put(product,500);

        System.out.println(map);

        System.err.println(map.get(product));


        product.setId(200);

        System.out.println(map);


        System.out.println(map.size());

        System.out.println(map.get(product));

    }

    public static void main(String[] args) {

//        withString();

        System.out.println("--------------------");
//        withInteger();

        WithMutable();
    }
}
