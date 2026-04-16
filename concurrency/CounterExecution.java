package concurrency;

import java.util.Arrays;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

// Implement a Counter class that can be safely incremented and read by multiple threads.
// Spawn 10 threads, each calling increment() 1000 times.
// The final value must always be exactly 10,000.
//class Counter {
//	private int value = 0;
//	synchronized void increment() { value++; }
//	synchronized int getValue() { return value; }
//}
//
//public class CounterExecution {
//	public static void main(String[] args) {
//		Counter counter = new Counter();
//		Thread[] threads = new Thread[10];
//
//		for (int i = 0; i < 10; i++) {
//			threads[i] = new Thread(() -> {
//				for (int j = 0; j < 500; j++) {
//					counter.increment();
//				}
//			});
//			threads[i].start();
//		}
//
//		Arrays.stream(threads).forEach(thread -> {
//			try {
//				thread.join();
//			} catch (InterruptedException exception) {
//				System.out.println("Interrupted");
//			}
//		});
//
//		System.out.println(counter.getValue());
//	}
//}


class Counter {
	private int value = 0;
	private final ReentrantLock re = new ReentrantLock();

	void increment() {
		re.lock();
		try {
			value++;
		} finally {
			re.unlock();
		}
	}
	int getValue() {
		re.lock();
		try {
			return value;
		} finally {
			re.unlock();
		}

	}
}

class CounterExecution {
	public static void main(String[] args) {
		Counter counter = new Counter();

		Thread threads[] = new Thread[10];
		for (int i=0; i<10; i++) {
			threads[i] = new Thread(() -> {
				for (int j=1; j<=1000; j++) {
					counter.increment();
				}
			});
			threads[i].start();
		}

		Arrays.stream(threads).forEach(thread -> {
			try {
				thread.join();
			} catch (InterruptedException e) {
				System.out.println(e);
			}
		});

		System.out.println(counter.getValue());
	}
}