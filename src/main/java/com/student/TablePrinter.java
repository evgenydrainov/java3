package com.student;

import java.util.List;

public class TablePrinter {

    public void print(List<BenchmarkResult> results) {
        System.out.printf("%-12s %-10s %-12s %-15s%n",
                "Collection", "Operation", "Iterations", "Time (ns)");
        System.out.println("-".repeat(52));
        for (BenchmarkResult r : results) {
            System.out.printf("%-12s %-10s %-12d %-15d%n",
                    r.getCollection(), r.getOperation(),
                    r.getIterations(), r.getNanoTime());
        }
    }
}
