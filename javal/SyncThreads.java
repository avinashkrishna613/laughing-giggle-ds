package javal;


class Dummy {

//	private static final Object lock1 = new Object();
//	private static final Object lock2 = new Object();
//
//	void method1() {
//		synchronized (lock1) {
//			System.out.println("Inside method1");
//		}
//	}
//
//	void method2() {
//		synchronized (lock2) {
//			System.out.println("Inside method2");
//		}
//	}

	synchronized void method1() throws InterruptedException {
		Thread.sleep(5000);
		System.out.println("Inside method1");
	}

	synchronized void method2() throws InterruptedException {
		Thread.sleep(5000);
		System.out.println("Inside method2");
	}
}

public class SyncThreads {
	public static void main(String[] args) throws InterruptedException {
		Dummy dummy = new Dummy();

		Thread t1 = new Thread(() -> {
			try {
				System.out.println("[t1] Trying to acquire lock...");
				dummy.method1();
				System.out.println("[t1] Released lock.");
			} catch (InterruptedException e) {
				throw new RuntimeException(e);
			}
		}, "Thread-1");

		Thread t2 = new Thread(() -> {
			try {
				System.out.println("[t2] Trying to acquire lock...");
				dummy.method2();
				System.out.println("[t2] Released lock.");
			} catch (InterruptedException e) {
				throw new RuntimeException(e);
			}
		}, "Thread-2");

		System.out.println("[t1] State: " + t1.getState()); // NEW - (just now created the thread)
		t1.start();
		System.out.println("[t1] State: " + t1.getState()); // RUNNING - just now we did thread.start()
		Thread.sleep(500); // give t1 a head start so it acquires the lock first

		System.out.println("[t2] State: " + t2.getState()); // NEW - (just now created the thread)
		t2.start();
		System.out.println("[t2] State: " + t2.getState()); // RUNNING - just now we did thread.start()
		Thread.sleep(1000); // wait a bit, then inspect thread states

		System.out.println("\n--- Thread State Snapshot ---");
		System.out.println("[t1] State: " + t1.getState()); // TIMED_WAITING (sleeping inside method1)
		System.out.println("[t2] State: " + t2.getState()); // BLOCKED (waiting for the lock held by t1)
		System.out.println("-----------------------------\n");
	}
}
