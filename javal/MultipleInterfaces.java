package javal;

@FunctionalInterface
interface InterfaceA {
    void methodA();

    // if in multiple inherited interfaces there are default methods with same signature,
    // the implementing class must override it to resolve the conflict
    default void defaultMethod() {
        System.out.println("Default method in InterfaceA");
    }
}

@FunctionalInterface
interface InterfaceB {
    void methodB();

    default void defaultMethod() {
        System.out.println("Default method in InterfaceB");
    }
}

@FunctionalInterface
interface InterfaceC {
    void methodC();

    default void defaultMethod() {
        System.out.println("Default method in InterfaceC");
    }
}

class ImplementingClass implements InterfaceA, InterfaceB, InterfaceC {
    @Override
    public void methodA() {
        System.out.println("Method A implementation");
    }

    @Override
    public void methodB() {
        System.out.println("Method B implementation");
    }

    @Override
    public void methodC() {
        System.out.println("Method C implementation");
    }

    @Override
    public void defaultMethod() {
        InterfaceA.super.defaultMethod(); // Call default method from InterfaceA
        System.out.println("Overridden default method in ImplementingClass");
    }
}

public class MultipleInterfaces {
    public static void main(String[] args) {
        ImplementingClass obj = new ImplementingClass();
        obj.methodA();
        obj.methodB();
        obj.methodC();
        obj.defaultMethod();
    }
}
