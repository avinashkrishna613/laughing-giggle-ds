package javal;

import java.util.Date;

// what volatile does, ensures the visibility of changes to variables across threads.
// When a variable is declared as volatile, it means that any thread that reads the variable will see the most up-to-date value, and any thread that writes to the variable will immediately make the new value visible to other threads.
// This is particularly important in multi-threaded environments where multiple threads may be accessing and modifying the same variable concurrently.
// By using volatile, you can prevent issues such as stale data and ensure proper synchronization between threads without the need for explicit locks or synchronization blocks.
public class VolatileKeyword {
	private boolean flag = true;

	void stopThread() {
		this.flag = false;
//		System.out.println("Thread stopped. : " + System.currentTimeMillis()); // system.out.println -> adds synchronization. hence memory barrier is added and the change to flag variable is visible to other threads.
	}

	void run() {
		int count = 0;
		while (this.flag) {
			count++;
		}
//		System.out.println("Running...: " + count + " " + System.currentTimeMillis());
	}

	public static void main(String[] args) throws InterruptedException {
		VolatileKeyword volatileKeyword = new VolatileKeyword();
		Thread thread = new Thread(() -> volatileKeyword.run());
		Thread thread2 = new Thread(() -> volatileKeyword.stopThread());
		thread.start();
		thread2.start();

		thread.join();
		thread2.join();
	}
}
