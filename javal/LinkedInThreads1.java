package javal;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

//  In a multithreaded environment, if one thread sets a value to 1, another modifies it to 5, and a third retrieves it — what will be returned?
public class LinkedInThreads1 {
	public static volatile int start = 0; // Ensures cross-thread visibility

	private static ThreadPoolExecutor getExecutor() {
		ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue<>());

		return threadPoolExecutor;
	}

	public static void main(String[] args) throws InterruptedException {
		// since it's an atomic integer, which is synchronized, we can see the valid results.
		// otherwise, we can't determine the behavior, because, thread access on shared variable will be non-deterministic
		// we will not know which thread will take precedence.
		// No ordering guarantee: Without synchronization primitives (locks, mutexes, semaphores, etc.), threads execute in an arbitrary, interleaved order.
		// Visibility problem: Even if Thread 1 writes 1 "first" in wall-clock time, Thread 3 might not see that write due to CPU caching (each core may have its own cached copy of the variable).
		// This is called a data race: concurrent unsynchronized access to shared mutable state where at least one access is a write.
//		AtomicInteger integer = new AtomicInteger(0);


//		ThreadPoolExecutor executor = getExecutor();
//		executor.execute(() -> {
//			start = 1;
//		});
//		executor.execute(() -> start = 5);
//		executor.execute(() -> System.out.println(start));

//		executor.close();
//		executor.shutdown();

		// instead of executor what if we do using plain threads
		Thread t1 = new Thread(() -> start = 1);
		t1.setPriority(1); // These are HINTS to the OS scheduler, but doesn't guarantee
		Thread t2 = new Thread(() -> start = 5);
		t2.setPriority(2);
		Thread t3 = new Thread(() -> start = 0);
		t3.setPriority(3);

		t1.start(); // Submits to OS scheduler — does NOT mean it runs first
//		t1.join();
		t2.start(); // Submits to OS scheduler
//		t2.join();
		t3.start(); // submits to OS scheduler
//		t3.join();

		// to make the result deterministic, we can do join() before the next thread starts
		System.out.println(start);
	}
}
