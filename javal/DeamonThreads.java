package javal;

public class DeamonThreads {
    public static void main(String[] args) throws InterruptedException {
        Thread normalThread = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                System.out.println("In normal thread: " + Thread.currentThread().getName() + " - " + i);
            }
        });
        Thread deamonThread = new Thread(() -> {
            for (int i = 0; i < 500; i++) {
                System.out.println("In deamon thread: " + Thread.currentThread().getName() + " - " + i);
            }
        });
        deamonThread.setDaemon(true);
        deamonThread.start();
        normalThread.start();

//        normalThread.join(); // Wait for the normal thread to finish
//        deamonThread.join(); // Wait for the deamon thread to finish (optional, as it will be terminated when main thread ends)

        System.out.println("In main thread: " + Thread.currentThread().getName());
    }
}
