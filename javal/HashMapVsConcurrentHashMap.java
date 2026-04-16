package javal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class HashMapVsConcurrentHashMap {

    public static void main(String[] args) throws InterruptedException {

        // HashMap is not thread-safe, it can lead to data corruption if accessed by multiple threads simultaneously
//        HashMap<String, String> hashMap = new HashMap<>();
//        hashMap.put("key1", null);
//        hashMap.put(null, "value1");
//        System.out.println("HashMap: " + hashMap);

        // ConcurrentHashMap is thread-safe, it allows concurrent read and write operations without locking the entire map
//        ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
//        concurrentHashMap.put("key1", "value1");
//        concurrentHashMap.put("key2", "value2");
//        concurrentHashMap.put(null, "value3"); // ConcurrentHashMap does not allow null keys or values
//        concurrentHashMap.put("key3", null); // ConcurrentHashMap does not allow null keys or values
//        System.out.println("ConcurrentHashMap: " + concurrentHashMap);

        // but why in the first place do we have concurrenthashmap exists?
//        HashMap<String, String> concurrentHashMap = new HashMap<>();
//        Thread thread1 = new Thread(() -> {
//            for (int i = 0; i < 1000; i++) {
//                concurrentHashMap.put("key" + i, "value" + i);
//            }
//            System.out.println("Thread 1 finished writing to HashMap");
//        });
//
//        Thread thread2 = new Thread(() -> {
//            for (int i = 0; i < 1000; i++) {
//                concurrentHashMap.put("key" + (i + 1000), "value" + (i + 1000));
//            }
//            System.out.println("Thread 2 finished writing to HashMap");
//        });
//
//        thread1.start();
//        thread2.start();
//
//        thread1.join();
//        thread2.join();
//
//        System.out.println("HashMap size: " + concurrentHashMap.size()); // The size may be less than 2000 due to data corruption


        Map<String, String> concurrentHashMap = Collections.synchronizedMap(new HashMap<>());
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                concurrentHashMap.put("key" + i, "value" + i);
            }
            System.out.println("Thread 1 finished writing to HashMap");
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                concurrentHashMap.put("key" + (i + 1000), "value" + (i + 1000));
            }
            System.out.println("Thread 2 finished writing to HashMap");
        });

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("HashMap size: " + concurrentHashMap.size());

    }

}
