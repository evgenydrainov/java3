package com.student;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int n = 10000;

        runBenchmark("ArrayList", new ArrayList<>(), n);
        runBenchmark("LinkedList", new LinkedList<>(), n);
    }

    private static void runBenchmark(String name, List<Integer> list, int n) {
        long start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            list.add(i);
        }
        long addTime = System.nanoTime() - start;

        Random random = new Random(42);
        start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            list.get(random.nextInt(list.size()));
        }
        long getTime = System.nanoTime() - start;

        start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            list.remove(list.size() - 1);
        }
        long removeTime = System.nanoTime() - start;

        System.out.println(name + " add: " + addTime + " ns");
        System.out.println(name + " get: " + getTime + " ns");
        System.out.println(name + " remove: " + removeTime + " ns");
    }
}
