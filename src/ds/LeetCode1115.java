package ds;

class PrintFoo implements Runnable {
	@Override
	public void run() {
		System.out.print("foo");
	}
}

class PrintBar implements Runnable {
	@Override
	public void run() {
		System.out.print("bar");
	}
}

class FooBar {
	private int n;
	private final Object lock;
	private boolean fooTurn = true;

	public FooBar(int n) {
		this.n = n;
		this.lock = new Object();
	}

	public void foo(Runnable printFoo) throws InterruptedException {
		for (int i = 0; i < n; i++) {
			synchronized (lock) {
				while (!fooTurn && i < n) {
					lock.wait();
				}
				if (i < n) {
					// printFoo.run() outputs "foo". Do not change or remove this line.
					printFoo.run();
					fooTurn = false;
					lock.notify();
				}
			}
		}
	}

	public void bar(Runnable printBar) throws InterruptedException {
		for (int i = 0; i < n; i++) {
			while (fooTurn && i < n) {
				lock.wait();
			}
			if (i < n) {
				// printBar.run() outputs "bar". Do not change or remove this line.
				printBar.run();
				fooTurn = true;
				lock.notify();
			}
		}
	}
}

public class LeetCode1115 {
	public static void main(String[] args) throws InterruptedException {
		PrintFoo printFoo = new PrintFoo();
		PrintBar printBar = new PrintBar();
		FooBar fooBar = new FooBar(10);
		fooBar.foo(printFoo);
		fooBar.bar(printBar);
	}
}
