package javal;

import java.util.List;

final class PersonD {
	private final String name;
	private final Integer age;
	private final List<String> nickNames;

	PersonD(String name, Integer age, List<String> nickNames) {
		this.name = name;
		this.age = age;
		this.nickNames = nickNames;
	}

	public String getName() { return this.name; }
	public Integer getAge() { return this.age; }
	public List<String> getNickNames() {
		List<String> copyOfNickNames = List.copyOf(this.nickNames);
		return copyOfNickNames;
	}
}

public class ImmutableClass {
	public static void main(String[] args) {
		PersonD test = new PersonD("test", 10, List.of("t1", "t2"));
		System.out.println(test.getName());
		System.out.println(test.getAge());
		System.out.println(test.getNickNames());

		test.getNickNames().add("t3");
		System.out.println(test.getNickNames());
	}
}
