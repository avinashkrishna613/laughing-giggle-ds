package concurrency;

import java.util.HashMap;
import java.util.Map;

public class HashMapAndThreadCoordination {
	private volatile static boolean firstThread = true;
	private volatile static boolean secondThread = true;
	private volatile static boolean thirdThread = true;
	private volatile static Integer turn = 0;
	private static Integer limit = 15;
	public static void main(String[] args) throws InterruptedException {
		Map<Integer, String> map = new HashMap<Integer, String>();
		Thread[] threads = new Thread[3];
		threads[0] = new Thread(() -> {
			while (turn <= limit) {
				synchronized (map) {
					while (!firstThread && turn <= limit) {
						try {
							map.wait();
						} catch (InterruptedException e) {
							e.printStackTrace();
						}
					}
					if (turn <= limit) {
						map.put(turn, Thread.currentThread().getName());
						turn++;
						firstThread = false;
						thirdThread = false;
						secondThread = true;
						map.notifyAll();
					}
				}
			}
		});
		threads[1] = new Thread(() -> {
			while (turn <= limit) {
				synchronized (map) {
					while (!secondThread && turn <= limit) {
						try {
							map.wait();
						} catch (InterruptedException e) {
							e.printStackTrace();
						}
					}
					if (turn <= limit) {
						map.put(turn, Thread.currentThread().getName());
						turn++;
						firstThread = false;
						secondThread = false;
						thirdThread = true;
						map.notifyAll();
					}
				}
			}
		});
		threads[2] = new Thread(() -> {
			while (turn <= limit) {
				synchronized (map) {
					while (!thirdThread && turn <= limit) {
						try {
							map.wait();
						} catch (InterruptedException e) {
							e.printStackTrace();
						}
					}
					if (turn <= limit) {
						map.put(turn, Thread.currentThread().getName());
						turn++;
						thirdThread = false;
						firstThread = true;
						secondThread = false;
						map.notifyAll();
					}
				}
			}
		});

		for (int i = 0; i < threads.length; i++) {
			threads[i].start();
		}
		for (int i = 0; i < threads.length; i++) {
			try {
				threads[i].join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println(map);
	}
}
