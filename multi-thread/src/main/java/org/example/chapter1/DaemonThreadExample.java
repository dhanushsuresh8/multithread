package org.example.chapter1;

/**
 * Daemon thread is the least priority thread.
 * The main thread do wait for the daemon thread to reach the terminal state.
 * Mostly the thread can be used to run throughout the application like GC.
 */

public class DaemonThreadExample {
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                try {
                    System.out.println("Seconds remaining to complete execution : " + (10 - i));
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        thread.setDaemon(true);
        thread.start();
        Thread.sleep(3000);
    }
}
