package com.student;

import java.util.List;

public class TablePrinter {

    public void print(List<BenchmarkResult> results) {
        System.out.printf("%-12s %-10s %-12s %-18s %-12s%n",
                "Collection", "Operation", "Iterations", "Time (ns)", "Time (ms)");
        System.out.println("-".repeat(70));
        for (BenchmarkResult r : results) {
            System.out.printf("%-12s %-10s %-12d %-18d %-12.3f%n",
                    r.getCollection(), r.getOperation(), r.getIterations(),
                    r.getNanoTime(), r.getNanoTime() / 1_000_000.0);
        }
    }
}
