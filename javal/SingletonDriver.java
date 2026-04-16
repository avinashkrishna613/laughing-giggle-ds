package javal;

final class Singleton {
	private volatile static Singleton singletonInstance = null;
	private static final Object mutex = new Object();

	private Singleton() {}

	public static Singleton getInstance() {
		if (singletonInstance == null) {
			synchronized (mutex) {
				if (singletonInstance == null) {
					singletonInstance = new Singleton();
				}
			}
		}
		return singletonInstance;
	}
}

public class SingletonDriver {
	public static void main(String[] args) {
		Thread thread1 = new Thread(() -> {
		   Singleton singleton = Singleton.getInstance();
			System.out.println("Thread 1: " + singleton);
		});

		Thread thread2 = new Thread(() -> {
			Singleton singleton = Singleton.getInstance();
			System.out.println("Thread 2: " + singleton);
		});

		thread1.start();
		thread2.start();
	}
}
