package concurrency;

public class ThreadLocalHelper {
	public static void main(String[] args) {
		ThreadLocal<String> threadLocal = ThreadLocal.withInitial(() -> "Initial Value");

		// Accessing the ThreadLocal variable in the main thread
		System.out.println("Main Thread: " + threadLocal.get()); // will give "Initial Value"

		// Creating a new thread to demonstrate ThreadLocal behavior
		Thread thread = new Thread(() -> {
			System.out.println("New Thread before setting: " + threadLocal.get()); // will give "Initial Value"
			threadLocal.set("New Thread Value");
			Thread newThread = new Thread(() -> {
				System.out.println("Nested Thread: " + threadLocal.get()); // will give "Initial Value"
				threadLocal.set("Nested Thread Value");
				System.out.println("Nested Thread after setting: " + threadLocal.get()); // will give "Nested Thread Value"
			});
			newThread.start();
			try {
				newThread.join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("New Thread after setting: " + threadLocal.get()); // will give "New Thread Value"
		});

		thread.start();

		// Wait for the new thread to finish
		try {
			thread.join();
			System.out.println("Main Thread after updating in new thread: " + threadLocal.get()); // will still give "Initial Value"
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
