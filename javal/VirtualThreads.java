package javal;

import java.util.concurrent.Executors;

public class VirtualThreads {
	public static void main(String[] args) {
		var executor = Executors.newVirtualThreadPerTaskExecutor();

		for (int i = 0; i < 1000; i++) {
			int taskNumber = i;
			executor.submit(() -> {
				System.out.println("Task " + taskNumber + " is running in a virtual thread! " + Thread.currentThread().getName());
			});
		}

		executor.shutdown();
	}
}