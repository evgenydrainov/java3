package com.student;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BenchmarkRunnerTest {

    @Test
    void runsAllOperationsForBothCollections() {
        BenchmarkRunner runner = new BenchmarkRunner(new int[]{500});
        List<BenchmarkResult> results = runner.runAll();
        assertEquals(6, results.size());
    }

    @Test
    void runsForEverySize() {
        BenchmarkRunner runner = new BenchmarkRunner(new int[]{100, 200, 300});
        List<BenchmarkResult> results = runner.runAll();
        assertEquals(18, results.size());
    }

    @Test
    void resultsContainBothCollections() {
        BenchmarkRunner runner = new BenchmarkRunner(new int[]{100});
        List<BenchmarkResult> results = runner.runAll();
        assertTrue(results.stream().anyMatch(r -> r.getCollection().equals("ArrayList")));
        assertTrue(results.stream().anyMatch(r -> r.getCollection().equals("LinkedList")));
    }
}
