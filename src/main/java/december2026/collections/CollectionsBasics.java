package main.java.december2026.collections;

import java.util.*;

public class CollectionsBasics {

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();

        list.add(12);
        list.add(90);
        list.add(90);
        list.add(14);
        list.add(23);
        list.add(54);
        list.add(50);

        Iterator<Integer> iterator = list.iterator();

        while (iterator.hasNext()){
            System.out.print(" " + iterator.next());
        }


        List<Integer> ll = new LinkedList<>();

        ll.add(12);
        ll.add(90);
        ll.add(90);
        ll.add(14);
        ll.add(23);
        ll.add(54);
        ll.add(50);

        System.out.println();
        Iterator<Integer> l_Iterator = ll.iterator();

        while (l_Iterator.hasNext()){
            System.out.print(" " + l_Iterator.next());
        }


    }
}
