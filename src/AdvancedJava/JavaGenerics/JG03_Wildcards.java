package AdvancedJava.JavaGenerics;

import java.util.ArrayList;
import java.util.List;

public class JG03_Wildcards {

    /*
     * WILDCARDS
     *
     * A wildcard (?) means "some type". Unlike a type parameter such as
     * <T extends Number>, a wildcard is used where a generic type is needed,
     * for example List<?> or List<? extends Number>.
     *
     * ?                  Unbounded wildcard: the element type is unknown.
     * ? extends Number   Upper bound: the unknown type is Number or a subtype.
     * ? super Integer    Lower bound: the unknown type is Integer or a supertype.
     *
     * With ? extends Number, values can safely be read as Number, but a Number
     * cannot safely be added: the actual list might be a List<Integer>.
     * With ? super Integer, Integer values can be added, but retrieved values
     * are only guaranteed to be Object. This is often summarized as PECS:
     * Producer Extends, Consumer Super.
     */
    private static List<? extends Number> getList() {
        // The returned value is a List<Integer>, which is a List of some Number subtype.
        return List.of(10, 20, 30);
    }

    public static void main(String[] args) {
        List<? extends Number> numbers = getList();
        Number first = numbers.get(0); // Safe to read as the upper bound, Number.
        System.out.println(first);

        // List<?> accepts a list of any element type, but its exact type is unknown.
        List<?> anything = List.of("text", 42);
        Object item = anything.get(0); // Only Object is guaranteed.
        System.out.println(item);

        // A lower-bounded wildcard is useful when adding values of a known subtype.
        List<? super Integer> integerSink = new ArrayList<Number>();
        integerSink.add(42); // Safe: Integer is Integer or a subtype of every allowed supertype.
        Object stored = integerSink.get(0); // The exact element type is unknown.
        System.out.println(stored);
    }
}
