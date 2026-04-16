package javal;

import java.util.concurrent.Callable;

class MyRunnable implements Runnable {
	@Override
	public void run() {
		System.out.println("Inside runnable.....");
	}
}

class MyCallable implements Callable {
	@Override
	public String call() {
		return "Inside callable.....";
	}
}

public class RunnableVsCallable {
	public static void main(String[] args) {
		Thread t1 = new Thread(new MyRunnable());
//		Thread t2 = new Thread(new MyCallable());
		t1.start();
//		t2.start();
	}
}
