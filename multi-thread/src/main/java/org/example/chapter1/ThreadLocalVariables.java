package org.example.chapter1;

public class ThreadLocalVariables {
    static int counter = 0;
    static ThreadLocal<String> threadLocal = ThreadLocal.withInitial(() -> "Test Value");

    public static void main(String[] args) {
        Runnable r = (() -> {
            System.out.println("Thread Name: " + Thread.currentThread().getName() + " initial value " + threadLocal.get());
            threadLocal.set(Thread.currentThread().getName());
            System.out.println("Thread Name: " + Thread.currentThread().getName() + " new value " + threadLocal.get());
        });

        Thread thread = new Thread(r, "Thread1");
        Thread thread2 = new Thread(r, "Thread2");
        thread.start();
        thread2.start();

        Runnable runnable = () -> {
            try {
                Thread.sleep(9999999);
            } catch (InterruptedException e) {

            }
            counter++;
        };

        ThreadGroup threadGroup = new ThreadGroup("ThreadGroup");
        for (int i = 0; i < 1000; i++) {
            Thread t = new Thread(threadGroup, runnable);
            t.start();
        }

        threadGroup.interrupt();
        System.out.println(counter);
    }
}
