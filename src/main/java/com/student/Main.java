package com.student;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int n = 10000;
        Benchmark benchmark = new Benchmark(n);
        List<BenchmarkResult> results = new ArrayList<>();

        collectResults("ArrayList", new ArrayList<>(), benchmark, results);
        collectResults("LinkedList", new LinkedList<>(), benchmark, results);

        new TablePrinter().print(results);
    }

    private static void collectResults(String name, List<Integer> list,
                                       Benchmark benchmark, List<BenchmarkResult> results) {
        results.add(new BenchmarkResult(name, "add", benchmark.getIterations(), benchmark.measureAdd(list)));
        results.add(new BenchmarkResult(name, "get", benchmark.getIterations(), benchmark.measureGet(list)));
        results.add(new BenchmarkResult(name, "remove", benchmark.getIterations(), benchmark.measureRemove(list)));
    }
}
