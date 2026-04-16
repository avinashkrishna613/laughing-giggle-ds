package javal;

class CustomException extends Exception {
    public CustomException(String message) {
        super(message);
    }
}

// Runtime exception (unchecked) represent programming errors like logic errors or improper use of an API.
// not checked at compile-time
class CustomRuntimeException extends RuntimeException {
    public CustomRuntimeException(String message) {
        super(message);
    }
}

public class ExceptionHandling {

    public static void throwCheckedException() throws CustomException {
        throw new CustomException("This is a checked exception");
    }

    public static void throwUncheckedException() {
        throw new CustomRuntimeException("This is an unchecked exception");
    }

    public static void main(String[] args) {
        try {
            throwCheckedException();
        } catch (CustomException e) {
            System.out.println("Caught checked exception: " + e.getMessage());
        }

        throwUncheckedException();
    }
}
