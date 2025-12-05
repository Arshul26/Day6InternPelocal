package com.javaEightFeatures;

import java.util.Comparator;
import java.util.function.Function;
import java.util.function.Predicate;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary){
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString(){
        return name + " (" + salary + ")";
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {

        System.out.println("===== PREDICATE EXAMPLES =====");

        // Predicate: condition check (returns true/false)
        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> isGreaterThan10 = n -> n > 10;

        System.out.println("Is 4 even? " + isEven.test(4));
        System.out.println("Is 15 even? " + isEven.test(15));

        // Predicate chaining (default methods)
        Predicate<Integer> combined = isEven.and(isGreaterThan10);
        System.out.println("Is 12 even and >10? " + combined.test(12));
        System.out.println("Is 8 even and >10? " + combined.test(8));



        System.out.println("\n===== FUNCTION EXAMPLES =====");

        // Function: takes input and returns output
        Function<Integer, Integer> square = n -> n * n;
        Function<Integer, Integer> doubleIt = n -> n * 2;

        System.out.println("Square of 5: " + square.apply(5));

        // Function chaining using default method
        Function<Integer, Integer> combinedFun = square.andThen(doubleIt);
        System.out.println("Square then double (3): " + combinedFun.apply(3));

        // Compose example (reverse order)
        Function<Integer, Integer> reverse = doubleIt.compose(square);
        System.out.println("Double then square (3): " + reverse.apply(3));



        System.out.println("\n===== COMPARATOR EXAMPLES =====");

        // Comparator: compare two objects
        Comparator<Integer> normalSort = Integer::compareTo;
        System.out.println("Compare 5 & 10: " + normalSort.compare(5, 10)); // -5

        Employee e1 = new Employee("John", 50000);
        Employee e2 = new Employee("Alice", 60000);
        Employee e3 = new Employee("John", 45000);

        // Comparator for Employees: first compare by name, then by salary
        Comparator<Employee> employeeComparator =
                Comparator.comparing((Employee emp) -> emp.name)
                        .thenComparing(emp -> emp.salary);


        System.out.println("Comparing e1 & e3 (same name): " +
                employeeComparator.compare(e1, e3));

        System.out.println("Comparing e1 & e2 (different names): " +
                employeeComparator.compare(e1, e2));



        System.out.println("\n===== FINAL OUTPUT CHECK =====");

        System.out.println("Employee 1: " + e1);
        System.out.println("Employee 2: " + e2);
        System.out.println("Employee 3: " + e3);
    }
}
