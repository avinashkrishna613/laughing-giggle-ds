package javal;

import java.io.*;

class Address {
	int id;
	String street;
}

class PersonS implements Serializable {
	private static final long serialVersionUID = 1L;
	private String name;
	private int age;
	private Address address;
	public PersonS(String name, int age, Address address) {
		this.name = name;
		this.age = age;
		this.address = address;
	}
	public PersonS(String name, int age) {
		this.name = name;
		this.age = age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {return this.age;}
	public void setAge(int age) {this.age = age;}
	public String toString() {
		return "[versionId=" + serialVersionUID +", name=" + name + ", age=" + age + "]";
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {}
}

public class SerializeAndDeserialize {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		// This will throw non-serializable exception because, we have address which is a non-serializable one
		// Address address = new Address();
		// PersonS p1 = new PersonS("Avinash", 27, address);

		PersonS p1 = new PersonS("Avinash", 27);

		ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("person.ser"));
		out.writeObject(p1);
		out.close();

		// Deserialize the object
		ObjectInputStream in = new ObjectInputStream(new FileInputStream("person.ser"));
		PersonS deserializedExample = (PersonS) in.readObject();
		in.close();

		System.out.println("After Serialization: " + deserializedExample);
		System.out.println("Password after deserialization: " + deserializedExample.getAge());
	}
}
