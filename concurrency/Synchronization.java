package concurrency;

import java.util.Hashtable;

final class DummyClass {
	private static DummyClass dummyClass = null;
	private DummyClass() {}
	public static DummyClass getInstance() {
		if (dummyClass == null) {
			synchronized (DummyClass.class) {
				if (dummyClass == null) {
					dummyClass = new DummyClass();
				}
			}
		}

		return dummyClass;
	}
	public synchronized void printData() throws InterruptedException {
		System.out.println("Acquired lock at : " + System.nanoTime() + " by : " + Thread.currentThread());
		Thread.sleep(1000);
		System.out.println("After sleeping 1000ms woke up!!!! " + this);
	}
}

public class Synchronization {
	public static void main(String[] args) {
//        Thread thread1 = new Thread(() -> {
//            try {
//                new DummyClass().printData();
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        });
//
//        Thread thread2 = new Thread(() -> {
//            try {
//                new DummyClass().printData();
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        });
//
//        thread1.start();
//        thread2.start();

		DummyClass dummyClass = DummyClass.getInstance();
		Thread thread3 = new Thread(() -> {
			try {
				dummyClass.printData();
			} catch (InterruptedException e) {
				throw new RuntimeException(e);
			}
		});

		Thread thread4 = new Thread(() -> {
			try {
				dummyClass.printData();
			} catch (InterruptedException e) {
				throw new RuntimeException(e);
			}
		});

		thread3.start();
		thread4.start();
	}
}
