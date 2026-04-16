package javal;

public class FunctionalInterfaces {

    @FunctionalInterface
    interface Comparable {
        int compareTo(Object object1, Object object2);
    }

    public static void main(String[] args) {
        Comparable comparator = (obj1, obj2) -> {
            if (obj1 instanceof Integer && obj2 instanceof Integer) {
                return Integer.compare((Integer) obj1, (Integer) obj2);
            }
            return 0;
        };

        System.out.println("Comparison Result: " + comparator.compareTo(5, 10)); // Output: -1
    }

}
