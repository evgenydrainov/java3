package com.student;

public class BenchmarkResult {

    private final String collection;
    private final String operation;
    private final int iterations;
    private final long nanoTime;

    public BenchmarkResult(String collection, String operation, int iterations, long nanoTime) {
        this.collection = collection;
        this.operation = operation;
        this.iterations = iterations;
        this.nanoTime = nanoTime;
    }

    public String getCollection() {
        return collection;
    }

    public String getOperation() {
        return operation;
    }

    public int getIterations() {
        return iterations;
    }

    public long getNanoTime() {
        return nanoTime;
    }
}
