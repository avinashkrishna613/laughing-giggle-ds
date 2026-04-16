package javal;

import java.io.Serializable;

class TransientExample implements Serializable {
    private int id;
    private String name;
    private transient String password; // This field will not be serialized

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

public class TransientKeyword {
    public static void main(String[] args) throws Exception {
        TransientExample example = new TransientExample();
        example.setId(1);
        example.setName("John Doe");
        example.setPassword("secret");

        System.out.println("Before Serialization: " + example);
        System.out.println("Password before serialization: " + example.getPassword());

        // Serialize the object
        java.io.ObjectOutputStream out = new java.io.ObjectOutputStream(new java.io.FileOutputStream("example.ser"));
        out.writeObject(example);
        out.close();

        // Deserialize the object
        java.io.ObjectInputStream in = new java.io.ObjectInputStream(new java.io.FileInputStream("example.ser"));
        TransientExample deserializedExample = (TransientExample) in.readObject();
        in.close();

        System.out.println("After Serialization: " + deserializedExample);
        System.out.println("Password after deserialization: " + deserializedExample.getPassword()); // This will print null
    }
}
