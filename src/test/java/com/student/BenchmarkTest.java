package com.student;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BenchmarkTest {

    @Test
    void addReturnsPositiveTime() {
        Benchmark benchmark = new Benchmark(100);
        long time = benchmark.measureAdd(new ArrayList<>());
        assertTrue(time > 0);
    }

    @Test
    void addPopulatesList() {
        Benchmark benchmark = new Benchmark(500);
        List<Integer> list = new ArrayList<>();
        benchmark.measureAdd(list);
        assertEquals(500, list.size());
    }

    @Test
    void getReturnsPositiveTime() {
        Benchmark benchmark = new Benchmark(100);
        List<Integer> list = new LinkedList<>();
        benchmark.measureAdd(list);
        long time = benchmark.measureGet(list);
        assertTrue(time > 0);
    }

    @Test
    void removeEmptiesList() {
        Benchmark benchmark = new Benchmark(200);
        List<Integer> list = new ArrayList<>();
        benchmark.measureAdd(list);
        benchmark.measureRemove(list);
        assertTrue(list.isEmpty());
    }

    @Test
    void getIterationsReturnsConfiguredValue() {
        Benchmark benchmark = new Benchmark(1234);
        assertEquals(1234, benchmark.getIterations());
    }
}
