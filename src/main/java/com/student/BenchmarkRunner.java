package com.student;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class BenchmarkRunner {

    private final int[] sizes;

    public BenchmarkRunner(int[] sizes) {
        this.sizes = sizes;
    }

    public List<BenchmarkResult> runAll() {
        List<BenchmarkResult> results = new ArrayList<>();
        for (int size : sizes) {
            Benchmark benchmark = new Benchmark(size);
            results.addAll(runFor("ArrayList", new ArrayList<>(), benchmark));
            results.addAll(runFor("LinkedList", new LinkedList<>(), benchmark));
        }
        return results;
    }

    private List<BenchmarkResult> runFor(String name, List<Integer> list, Benchmark benchmark) {
        List<BenchmarkResult> results = new ArrayList<>();
        results.add(new BenchmarkResult(name, "add", benchmark.getIterations(), benchmark.measureAdd(list)));
        results.add(new BenchmarkResult(name, "get", benchmark.getIterations(), benchmark.measureGet(list)));
        results.add(new BenchmarkResult(name, "remove", benchmark.getIterations(), benchmark.measureRemove(list)));
        return results;
    }
}
