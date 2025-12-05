package com.javaEightFeatures;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Collection;
import java.util.stream.Collectors;

public class StreamDaily {
    public static void main(String[] args) {
        List<Integer> newList = Arrays.asList(93, 12, 90, 20, 25, 30);
        newList.stream()
                .sorted()
                .forEach(System.out::println);

        List<List<Integer>> combined = Arrays.asList(
                Arrays.asList(1,2,3),
                Arrays.asList(4,5,6)
        );
       List<Integer> list = combined.stream()
                .flatMap(Collection::stream).collect(Collectors.toList());
        System.out.println(list);

        List<Integer> numbers = Arrays.asList(3, 5, 7, 9, 11, 13, 15);
        System.out.println("After Limit");
        numbers.stream()
                .limit(3)
                .forEach(System.out::println);

        List<Integer> numbersnew = Arrays.asList(3, 5, 7, 9, 11, 13, 15);
        System.out.println("After Skip");
        numbersnew.stream()
                .skip(3)
                .forEach(System.out::println);
    }
}
