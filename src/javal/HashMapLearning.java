package javal;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;

// https://www.reddit.com/r/javahelp/comments/aec4sb/comment/edo7w9a/

class Person {
	String name;
	int age;

	Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	@Override
	public int hashCode() {
		return Objects.hash(name, age); // content-based hash
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof Person)) return false;
		Person p = (Person) o;
		return age == p.age && Objects.equals(name, p.name);
	}
}


public class HashMapLearning {

	private static void hashSetLearning() {
		HashSet<Person> stringHashSet = new HashSet<>();

		Person p = new Person("Alice", 30);
		stringHashSet.add(p);

		p.age = 31;
		System.out.println("Hashset contains : " + stringHashSet.contains(p));

		// Even iteration finds it, but contains() fails
		for (Person person : stringHashSet) {
			System.out.println(person.name + " " + person.age); // prints "Alice" — it's still there, orphaned!
		}
	}

	public static void main(String[] args) {
		hashSetLearning();

		Map<String, String> map = new HashMap<>();
		map.put("key1", "value1");
		map.put("key2", "value2");

		Thread writeThread = new Thread(() -> {
			for (int i = 3; i <= 5; i++) {
				// structurally modifying the map
				map.put("key" + i, "value" + i);
				// structurally not modifying the map
//                map.put("key1", "value" + i);
				System.out.println("Added: key" + i + " " + System.nanoTime());
			}
		});

		map.put(null, "nullValue"); // Adding a null key to demonstrate HashMap behavior

		Thread readThread = new Thread(() -> {
			// fail-fast iterator
			map.entrySet().forEach(entry -> {
				System.out.println("Read: " + entry.getKey() + " -> " + entry.getValue() + " " + System.nanoTime());
			});
		});

		writeThread.start();
		readThread.start();

		try {
			writeThread.join();
			readThread.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
