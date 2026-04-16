package concurrency;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class CallableExample implements Callable<Integer> {
	@Override
	public Integer call() throws InterruptedException {
		Thread.sleep(1000);
		System.out.println(Thread.currentThread().getName());
		return 10;
	}
}

public class FutureVsCompletableFuture {
	public static void main(String[] args) throws ExecutionException, InterruptedException {
		ExecutorService executorService = Executors.newFixedThreadPool(2);
		Future<Integer> submit = executorService.submit(new CallableExample()); // uses threadpoolexecutor
		executorService.shutdown();
		System.out.println(submit.isDone());
		System.out.println(submit.get());


		System.out.println("===== Completable Future =====");
		CompletableFuture<Integer> completableFuture = CompletableFuture.supplyAsync(() -> {
			try {
				System.out.println(Thread.currentThread().getName()); // uses fork join pool.
				return new CallableExample().call();
			} catch (Exception exception) {
				System.out.println("Exception Occured");
			}
			return -1;
		});
		// we attach the callback, they run in separate thread and don't block main thread
		completableFuture.thenAccept((e) -> System.out.println(Thread.currentThread().getName() + e));
	}
}
