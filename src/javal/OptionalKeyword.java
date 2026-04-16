package javal;

import java.util.Optional;

public class OptionalKeyword {
    public static void main(String[] args) {
        // Optional is a container object which may or may not contain a non-null value.
        // It is used to represent the presence or absence of a value and to avoid null pointer exceptions.

        // Example of using Optional
        String name = "John";
        Optional<String> optionalName = Optional.ofNullable(name);

        // Check if value is present
        if (optionalName.isPresent()) {
            System.out.println("Name: " + optionalName.get());
        } else {
            System.out.println("Name is not present");
        }

        optionalName.map(String::toUpperCase).ifPresent(System.out::println);

        // other alternative to check if value is present
        optionalName.ifPresent(n -> System.out.println("Name: " + n));

        // Example of using Optional with a method that may return null
        Optional<String> optionalValue = Optional.ofNullable(null);

        // Use orElse to provide a default value if the optional is empty
        String result = optionalValue.orElse("Default Value");
        System.out.println("Result: " + result);
    }
}
