package javal;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class JavaStreams {
    public static void main(String[] args) {
        // Count character frequency in a string using streams
        String exampleString = "blabla";
        Map<Character, Long> collect = exampleString.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(ch -> ch, Collectors.counting()));
        // O(n) -> time, O(n) -> space
        System.out.println(collect);
        Map<Character, Integer> collect1 = exampleString.chars().mapToObj(ch -> (char) ch).collect(Collectors.toMap(ch -> ch, ch -> 1, Integer::sum));
        // O(n) -> time, O(n) -> space
        System.out.println(collect1);


        // Given a list of numbers / employee salaries, find the second highest distinct value.
        List<Integer> integers = List.of(1, 2, 3, 4, 5);
        Integer secondHighestSalary = integers.stream().sorted((a, b) -> a > b ? -1 : a == b ? 0 : 1).collect(Collectors.toList()).get(1);
        // O(nlog(n)) -> time, O(n) -> space
        System.out.println("Second heighest salary : " + secondHighestSalary);
        Optional<Integer> first = integers.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        // O(nlog(n)) -> time, O(1) -> space
        System.out.println("Second highest salary : " + first.get());

        // Given a list of integers, partition them into even and odd numbers.
        List<Integer> listOfIntegers = List.of(1, 2, 3, 4, 5);
        Map<String, LinkedList> stringLinkedListMap = listOfIntegers.stream().collect(Collectors.toMap(integer -> {
            if (integer % 2 == 0) return "Even";
            else return "Odd";
        }, integer -> {
            LinkedList list = new LinkedList<>();
            list.addLast(integer);
            return list;
        }, (oldValue, newValue) -> {
            oldValue.addAll(newValue);
            return oldValue;
        }));
        System.out.println("Even odd partition by Collectors.toMap : " + stringLinkedListMap);
        Map<Boolean, List<Integer>> collect2 = listOfIntegers.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println("Even odd partition by Collectors.PartitioningBy : " + collect2);

        // find numbers divisible by 5 n in a list of integers
        List<Integer> integers1 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> divisibleBy5 = integers1.stream().filter(x -> x % 5 == 0).collect(Collectors.toList());
        System.out.println("Numbers divisible by 5 are : " + divisibleBy5);

        // sort elements in descending order
        List<Integer> integers2 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> descendingOrder = integers2.stream().sorted(Collections.reverseOrder()).collect(Collectors.toList());
        System.out.println("Sorted in Descending order : " + descendingOrder);

        // Find the nth smallest element in an array
        int[] elementsArray = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int n = 5;
        Integer nthSmallestElement = Arrays.stream(elementsArray).sorted().skip(n-1).findFirst().orElse(-1);
        System.out.println("Nth smallest element in array : " + nthSmallestElement);

        // Get the last element in an array
        int[] newArray = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
        int lastElement = Arrays.stream(newArray).reduce((one, two) -> two).orElse(-1);
        int anotherWayOfLastElement = Arrays.stream(newArray).skip(newArray.length-1).findFirst().orElse(-1);
        System.out.println("Last element in array : " + lastElement + " " + anotherWayOfLastElement);

        // Add prefix [, suffix ], and delimiter , for words in a String array
        String[] strings = new String[]{"Apple", "Banana", "Orange"};
        String reducedString = "[" + Arrays.stream(strings).reduce((one, two) -> one + "," + two).orElse("") + "]";
        String anotherWayOfReducedString = Arrays.stream(strings).collect(Collectors.joining(",", "[", "]"));
        System.out.println("Added prefix suffix and delimiter : " + reducedString + " " + anotherWayOfReducedString);

        //  Find sum of first 2 numbers in a list
        List<Integer> inputList = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Integer first2Sum = inputList.stream().limit(2).mapToInt(Integer::intValue).sum();
        System.out.println("Sum of first 2 numbers in a list: " + first2Sum);

        // Find sum of unique elements in a list
        List<Integer> duplicateList = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Integer sumOfUniqueElements = duplicateList.stream().distinct().reduce((one, two) -> one + two).orElse(-1);
        Integer anotherWayOfSumOfUniqueElements = duplicateList.stream().distinct().mapToInt(Integer::intValue).sum();
        System.out.println("Sum of unique elements in a list : " + sumOfUniqueElements + " " + anotherWayOfSumOfUniqueElements);

        // Find the second-largest number in an array
        int[] inputArray1 = new int[]{55, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
        Integer secondLargestNumber = Arrays.stream(inputArray1).boxed().sorted(Collections.reverseOrder()).skip(1).findFirst().orElse(-1);
        System.out.println("Second largest number in an array: " + secondLargestNumber);

        // Find words in a sentence with k vowels
        String sentence = "Hi! hello good morning. How are you?";
        int k = 2;
        Set<String> wordsWithKVowels = Arrays.stream(sentence.split(" ")).map(String::toLowerCase).filter((word) -> {
            int count = 0;
            for (char c : word.toCharArray()) {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') count++;
            }
            return count >= k;
        }).collect(Collectors.toSet());
        System.out.println("Words with k vowels : " + wordsWithKVowels);

        // java parallel streams learning example
        System.out.println("Parallel stream example : ");
        List<Integer> integers3 = List.of(1, 2, 3, 4, 5);
        Map<Boolean, Long> collect3 = integers3.stream().parallel()
                .collect(Collectors.partitioningBy(x -> x % 2 == 0, Collectors.counting()));
        System.out.println(collect3);

        // occurrence of words in java streams
        String sentence1 = "hero is here to be a hero in a movie titles hero.";
        Map<String, Long> collect4 = Arrays.stream(sentence1.split(" ")).collect(Collectors.groupingBy(w -> w, Collectors.counting()));
        System.out.println(collect4);
    }

}
