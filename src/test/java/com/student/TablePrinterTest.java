package com.student;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

class TablePrinterTest {

    @Test
    void printsHeader() {
        String output = capture(() -> new TablePrinter().print(List.of()));
        assertTrue(output.contains("Collection"));
        assertTrue(output.contains("Operation"));
        assertTrue(output.contains("Iterations"));
        assertTrue(output.contains("Time (ns)"));
        assertTrue(output.contains("Time (ms)"));
    }

    @Test
    void printsResultRow() {
        BenchmarkResult result = new BenchmarkResult("ArrayList", "add", 1000, 12345L);
        String output = capture(() -> new TablePrinter().print(List.of(result)));
        assertTrue(output.contains("ArrayList"));
        assertTrue(output.contains("add"));
        assertTrue(output.contains("1000"));
        assertTrue(output.contains("12345"));
    }

    @Test
    void printsAllRows() {
        List<BenchmarkResult> results = List.of(
                new BenchmarkResult("ArrayList", "add", 1000, 100L),
                new BenchmarkResult("LinkedList", "remove", 1000, 200L)
        );
        String output = capture(() -> new TablePrinter().print(results));
        assertTrue(output.contains("ArrayList"));
        assertTrue(output.contains("LinkedList"));
        assertTrue(output.contains("remove"));
    }

    private String capture(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer));
        try {
            action.run();
        } finally {
            System.setOut(original);
        }
        return buffer.toString();
    }
}
