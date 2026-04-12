package com.student;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int n = 10000;

        List<Integer> arrayList = new ArrayList<>();
        long start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            arrayList.add(i);
        }
        long arrayListTime = System.nanoTime() - start;
        System.out.println("ArrayList add " + n + " times: " + arrayListTime + " ns");

        List<Integer> linkedList = new LinkedList<>();
        start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            linkedList.add(i);
        }
        long linkedListTime = System.nanoTime() - start;
        System.out.println("LinkedList add " + n + " times: " + linkedListTime + " ns");
    }
}
