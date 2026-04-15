package com.student;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        int[] sizes = {1000, 2000, 5000};
        List<BenchmarkResult> results = new BenchmarkRunner(sizes).runAll();
        new TablePrinter().print(results);
    }
}
