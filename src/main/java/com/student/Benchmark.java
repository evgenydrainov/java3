package com.student;

import java.util.List;
import java.util.Random;

public class Benchmark {

    private final int iterations;

    public Benchmark(int iterations) {
        this.iterations = iterations;
    }

    public int getIterations() {
        return iterations;
    }

    public long measureAdd(List<Integer> list) {
        long start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            list.add(i);
        }
        return System.nanoTime() - start;
    }

    public long measureGet(List<Integer> list) {
        Random random = new Random(42);
        long start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            list.get(random.nextInt(list.size()));
        }
        return System.nanoTime() - start;
    }

    public long measureRemove(List<Integer> list) {
        long start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            list.remove(list.size() - 1);
        }
        return System.nanoTime() - start;
    }
}
