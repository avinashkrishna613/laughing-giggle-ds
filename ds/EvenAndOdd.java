package ds;


public class EvenAndOdd {
    private Object lock = new Object();
    private boolean isOddTurn = false;
    private int start = 0;


    void printEvenOdd() {
        int number = 15;

        Thread evenThread = new Thread(() -> {
            while (start <= number) {
                synchronized (lock) {
                    while (isOddTurn && start <= number) {
                        System.out.println("checking is odd turn.....");
                        try {
                            lock.wait();
                            System.out.println(Thread.currentThread().getState());
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    if (start <= number) {
                        System.out.println("Even Thread : " + start + " ");
                        start++;
                        isOddTurn = true;
                        lock.notify();
                    }
                }
            }
        });

        Thread oddThread = new Thread(() -> {
            while (start <= number) {
                synchronized (lock) {
                    while (!isOddTurn && start <= number) {
                        System.out.println("checking its even turn.....");
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    if (start <= number) {
                        System.out.println("Odd Thread : " + start + " ");
                        start++;
                        isOddTurn = false;
                        lock.notify();
                    }
                }
            }
        });

        oddThread.start();
        evenThread.start();

        try {
            oddThread.join();
            evenThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }


    public static void main(String[] args) {
        EvenAndOdd evenAndOdd = new EvenAndOdd();
        evenAndOdd.printEvenOdd();
    }
}
