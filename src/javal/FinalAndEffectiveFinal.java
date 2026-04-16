package javal;

public class FinalAndEffectiveFinal {
	public static void main(String[] args) {
		System.out.println("Classloader of this class:"
				+ FinalAndEffectiveFinal.class.getClassLoader());
		System.out.println("Classloader of this class:"
				+ Thread.class.getClassLoader());


		final int a = 10; // final variable, cannot be reassigned
		int b = 20; // non-final variable, can be reassigned

		// a = 15; // This will cause a compile-time error because 'a' is final
		b = 25; // This is allowed because 'b' is not final

		int d;
		d = 50; // This is allowed because 'd' is not final and can be assigned later

		System.out.println("Final variable a: " + a);
		System.out.println("Non-final variable b: " + b);

		// Effective final example
		int c = 30; // This variable is effectively final because it is not reassigned after initialization

		Runnable runnable = () -> {
			System.out.println("Effective final variable c: " + c);
		};
//		c = 40; // This is allowed because 'c' is not used in the lambda expression before this point

		new Thread(runnable).start();
	}
}
