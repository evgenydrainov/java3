package com.student;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int n = 10000;
        Benchmark benchmark = new Benchmark(n);

        runFor("ArrayList", new ArrayList<>(), benchmark);
        runFor("LinkedList", new LinkedList<>(), benchmark);
    }

    private static void runFor(String name, List<Integer> list, Benchmark benchmark) {
        long addTime = benchmark.measureAdd(list);
        long getTime = benchmark.measureGet(list);
        long removeTime = benchmark.measureRemove(list);

        System.out.println(name + " add: " + addTime + " ns");
        System.out.println(name + " get: " + getTime + " ns");
        System.out.println(name + " remove: " + removeTime + " ns");
    }
}
