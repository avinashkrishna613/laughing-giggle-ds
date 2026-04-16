package javal;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class HashMapVsLinkedHashMap implements Serializable {

    private static void mutabilityVsImmutability() {
        Map<String, String> mutableMap = new HashMap<>();
        mutableMap.put("Key1", "Value1");
        mutableMap.put("Key2", "Value2");
        System.out.println("Mutable Map before modification: " + mutableMap);
        mutableMap.put("Key3", "Value3");
        System.out.println("Mutable Map after modification: " + mutableMap);

        final Map<String, String> immutableMap = Map.of("KeyA", "ValueA", "KeyB", "ValueB");
        System.out.println("Immutable Map: " + immutableMap);
        // The following line would throw UnsupportedOperationException
        immutableMap.put("KeyB", "ValueC");

        final List<String> stringList = List.of("One", "Two", "Three");
        System.out.println("Immutable list : " + stringList);
        // The following line would throw UnsupportedOperationException
        stringList.add("Four");


        List<String> list = Arrays.asList("one", "two", "three");
        List<String> immutableList = Collections.unmodifiableList(list);
        // list.add("four"); // This will work since 'list' is still mutable
        System.out.println("Unmodifiable List: " + immutableList);
        immutableList.set(0, "four"); // This will throw UnsupportedOperationException
    }


    public static void main(String[] args) {

        mutabilityVsImmutability();

        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("One", 1);
        linkedHashMap.put("Two", 2);
        linkedHashMap.put("Three", 3);
        linkedHashMap.put("Four", 4);
        System.out.println("LinkedHashMap: ");
        linkedHashMap.get("Two"); // Access an element to show order is maintained
        for(Map.Entry<String, Integer> entry : linkedHashMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("One", 1);
        hashMap.put("Two", 2);
        hashMap.put("Three", 3);
        hashMap.put("Four", 4);
        System.out.println("HashMap: ");
        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
