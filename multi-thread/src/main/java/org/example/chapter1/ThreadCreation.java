package org.example.chapter1;

public class ThreadCreation {
    /**
    public static void main(String[] args) throws InterruptedException {
        Thread thread = Thread.currentThread();
        System.out.println(thread.getName());
        thread.setName("Thread");
        Thread.sleep(3000);
        System.out.println(thread.getName());
    }
    */

    //Two ways to create a thread.
    // 1. Extending the Thread class
    // 2. Implementing the Runnable Interface.

    /**
     * 1. Extending the Thread class
    public static void main(String[] args) {
        System.out.println("[1] Current thread: " + Thread.currentThread().getName());
        Thread thread = new Thread(new MyThread());
        thread.start();
        System.out.println("[3] Current thread: " + Thread.currentThread().getName());
    }

    static class MyThread extends Thread {
        @Override
        public void run() {
            System.out.println("[2] Current thread: " + Thread.currentThread().getName());
        }
    }
     */

    /**
     * 2. Implementing Runnable interface.
     */
    public static void main(String[] args) throws InterruptedException {
        System.out.println("[1] Current thread: " + Thread.currentThread().getName());
        Thread thread = new Thread(() -> {
            System.out.println("[2] Current thread: " + Thread.currentThread().getName());
        });
        thread.start();
        // Thread.join() is used to pause the execution of the current thread until another thread finishes.
        // There is also overloaded version of join to specify the wait time.
        thread.join();
        System.out.println("[3] Current thread: " + Thread.currentThread().getName());
    }
}
