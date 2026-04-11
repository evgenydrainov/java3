package com.student;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        int n = 10000;
        ArrayList<Integer> list = new ArrayList<>();
        long start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            list.add(i);
        }
        long elapsed = System.nanoTime() - start;
        System.out.println("ArrayList add " + n + " times: " + elapsed + " ns");
    }
}
