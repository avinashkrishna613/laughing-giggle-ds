package concurrency;

// Implement a program to print "Thread1" and "Thread2" from two parallel threads in sequential order.
public class ConcurrentThreadsExecution {

	private volatile static boolean firstThread = true;
	private volatile static int iterations = 10;
	private static final Object lock = new Object();

	public static void main(String[] args) {

		Thread thread1 = new Thread(() -> {
			while (iterations > 0) {
				synchronized (lock) {
					while (!firstThread && iterations > 0) {
						try {
							lock.wait();
						} catch (InterruptedException e) {
							e.printStackTrace();
						}
					}
					if (iterations > 0) {
						System.out.println(Thread.currentThread().getName() + "\t" + " Thread 1");
						firstThread = false;
						lock.notifyAll();
						iterations--;
					}
				}
			}
		});

		Thread thread2 = new Thread(() -> {
			while (iterations > 0) {
				synchronized (lock) {
					while (firstThread && iterations > 0) {
						try {
							lock.wait();
						} catch (InterruptedException e) {
							e.printStackTrace();
						}
					}
					if (iterations > 0) {
						System.out.println(Thread.currentThread().getName() + "\t" + " Thread 2");
						firstThread = true;
						lock.notifyAll();
						iterations--;
					}
				}
			}
		});

		try {
			thread1.start();
			thread2.start();

			thread1.join();
			thread2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}
}
