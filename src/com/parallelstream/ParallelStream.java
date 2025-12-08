package com.parallelstream;

public class ParallelStream {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();

        //Using sequential stream to process a large range of numbers
        long sum1 = java.util.stream.IntStream.rangeClosed(1, 1_000_000)
                .filter(n -> n % 2 == 0) // Filter even numbers
                .sum(); // Sum the even numbers
        long endTime1 = System.currentTimeMillis();
        System.out.println("Sum of even numbers from 1 to 1,000,000: " + sum1);
        System.out.println("Time taken with sequential stream: " + (endTime1 - startTime) + " ms");

        // Using parallel stream to process a large range of numbers
        long sum = java.util.stream.IntStream.rangeClosed(1, 1_000_000)
                .parallel() // Enable parallel processing
                .filter(n -> n % 2 == 0) // Filter even numbers
                .sum(); // Sum the even numbers

        long endTime = System.currentTimeMillis();

        System.out.println("Sum of even numbers from 1 to 1,000,000: " + sum);
        System.out.println("Time taken with parallel stream: " + (endTime - startTime) + " ms");
    }
}
