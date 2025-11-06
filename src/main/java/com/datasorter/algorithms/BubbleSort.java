package com.datasorter.algorithms;

import com.datasorter.model.SortResult;

public class BubbleSort implements SortAlgorithm {

    @Override
    public SortResult sort(int[] array) {
        long startTime = System.nanoTime();
        long stepCount = 0;
        int[] arr = array.clone();

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                stepCount++; // Comparison step
                if (arr[j] > arr[j + 1]) {
                    // Swap elements
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    stepCount++; // Swap step
                }
            }
        }

        long endTime = System.nanoTime();
        return new SortResult(arr, endTime - startTime, stepCount, "Bubble Sort");
    }
}