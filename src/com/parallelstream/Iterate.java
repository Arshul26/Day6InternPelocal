package com.parallelstream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Iterate {
    public static void main(String[] args) {
        //ArrayList<Integer> list = new ArrayList<>(); This is not thread-safe

        for(int i=0; i<=10; i++) {
            List<Integer> list = Stream.iterate(0, n -> n+1).parallel().limit(20)
                    .collect(Collectors.toList());
            System.out.println(list);
            System.out.println(list.size());
        }

        for(int i=0; i<=10; i++) {
            List<Integer> list2 = Stream.iterate(0, n -> n+1).parallel().limit(20)
                    .collect(Collectors.toCollection(ArrayList::new));// ArrayList::new is using method reference
            System.out.println(list2);
            System.out.println(list2.size());
        }
    }
}
