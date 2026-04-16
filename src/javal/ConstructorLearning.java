package javal;

public class ConstructorLearning {
	ConstructorLearning() {
		// ConstructorLearning();
		// this(); recursive call error

		// This is allowed without any compilation issues, but during run time it will throw stackoverflow exception.
		ConstructorLearning s = new ConstructorLearning();
	}

	public static void main(String[] args) {
		ConstructorLearning constructorLearning = new ConstructorLearning();
	}
}
