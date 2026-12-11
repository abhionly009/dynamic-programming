package main.java.december2026.collections;
import java.util.*;

public class TimeMeasurementsOfArrayListAndLinkedList {


        static final int SIZE = 10_000;
        static volatile long result;

        static List<Integer> createArrayList() {
            List<Integer> list = new ArrayList<>();
            for (int i = 0; i < SIZE; i++) {
                list.add(i);
            }
            return list;
        }

        static List<Integer> createLinkedList() {
            List<Integer> list = new LinkedList<>();
            for (int i = 0; i < SIZE; i++) {
                list.add(i);
            }
            return list;
        }

        static void measure(String operation, Runnable task) {
            // Warm-up
            for (int i = 0; i < 3; i++) {
                task.run();
            }

            long start = System.nanoTime();
            task.run();
            long end = System.nanoTime();

            System.out.printf("%-35s %10d ns%n",
                    operation, end - start);
        }

        public static void main(String[] args) {

            int repetitions = 5000;

            System.out.println("ArrayList Performance");
            System.out.println("------------------------------");

            // 1. Random access
            List<Integer> array = createArrayList();

            List<Integer> finalArray = array;
            measure("ArrayList - Random Access", () -> {
                long sum = 0;
                for (int i = 0; i < 1_000_000; i++) {
                    sum += finalArray.get(5000);
                }
                result = sum;
            });

            // 2. Insert and remove at beginning
            array = createArrayList();
            final List<Integer> array1 = array;

            measure("ArrayList - Beginning Insert/Remove", () -> {
                for (int i = 0; i < repetitions; i++) {
                    array1.add(0, -1);
                    array1.remove(0);
                }
            });

            // 3. Insert and remove in middle
            array = createArrayList();
            final List<Integer> array2 = array;

            measure("ArrayList - Middle Insert/Remove", () -> {
                int middle = SIZE / 2;
                for (int i = 0; i < repetitions; i++) {
                    array2.add(middle, -1);
                    array2.remove(middle);
                }
            });

            // 4. Iterate
            array = createArrayList();
            final List<Integer> array3 = array;

            measure("ArrayList - Iteration", () -> {
                long sum = 0;
                for (int r = 0; r < repetitions; r++) {
                    for (int value : array3) {
                        sum += value;
                    }
                }
                result = sum;
            });


            System.out.println("\nLinkedList Performance");
            System.out.println("------------------------------");

            // 1. Random access
            List<Integer> linked = createLinkedList();

            List<Integer> finalLinked = linked;
            measure("LinkedList - Random Access", () -> {
                long sum = 0;
                for (int i = 0; i < 1_000_000; i++) {
                    sum += finalLinked.get(5000);
                }
                result = sum;
            });

            // 2. Insert and remove at beginning
            linked = createLinkedList();
            final List<Integer> linked1 = linked;

            measure("LinkedList - Beginning Insert/Remove", () -> {
                LinkedList<Integer> list = (LinkedList<Integer>) linked1;
                for (int i = 0; i < repetitions; i++) {
                    list.addFirst(-1);
                    list.removeFirst();
                }
            });

            // 3. Insert and remove in middle
            linked = createLinkedList();
            final List<Integer> linked2 = linked;

            measure("LinkedList - Middle Insert/Remove", () -> {
                int middle = SIZE / 2;
                for (int i = 0; i < repetitions; i++) {
                    linked2.add(middle, -1);
                    linked2.remove(middle);
                }
            });

            // 4. Iterate
            linked = createLinkedList();
            final List<Integer> linked3 = linked;

            measure("LinkedList - Iteration", () -> {
                long sum = 0;
                for (int r = 0; r < repetitions; r++) {
                    for (int value : linked3) {
                        sum += value;
                    }
                }
                result = sum;
            });
        }
    }


