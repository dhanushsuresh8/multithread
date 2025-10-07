package org.example.chapter1;

public class ThreadManagement {
    /**
     *  Thread priorities.
     *      The thread with the higher priority will be scheduled earlier than the thread
     *      with lower priority by the Thread Scheduler. (The MAX:10, MIN:1 and the default NORM:5)
     *      This doesn't need to be taken into consideration for code correctness.
     *
    public static void main(String[] args) throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + ": Priority " + Thread.currentThread().getPriority());

        Thread thread1 = new Thread(() -> {
            Thread thread = Thread.currentThread();
            System.out.println(thread.getName() + ": Priority " + thread.getPriority());
        });
        thread1.setPriority(Thread.MIN_PRIORITY);
        thread1.setName("thread1");

        Thread thread2 = new Thread(() -> {
            Thread thread = Thread.currentThread();
            System.out.println(thread.getName() + ": Priority " + thread.getPriority());
        });
        thread2.setPriority(Thread.MAX_PRIORITY);
        thread2.setName("thread2");

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();
    }
     */

    /**
     * Thread State. The following are the states of the Thread.
     *      NEW
     *          A thread that has not yet started is in this state.
     *
     *      RUNNABLE
     *          A thread executing in the Java virtual machine is in this state.
     *
     *      BLOCKED
     *          A thread that is blocked waiting for a monitor lock is in this state.
     *
     *      WAITING
     *          A thread that is waiting indefinitely for another thread to perform a particular action is in this state.
     *
     *      TIMED_WAITING
     *          A thread that is waiting for another thread to perform an action for up to a specified waiting time is in this state.
     *
     *      TERMINATED
     *          A thread that has exited is in this state.
     *
     */
    public static void main(String[] args) throws InterruptedException {
        System.out.println("[1] Main thread state : " + Thread.currentThread().getState());

        Thread thread = new Thread(() -> {
            System.out.println("[2] New thread state : " + Thread.currentThread().getState());
        });
        System.out.println("[3] New thread state : " + thread.getState());

        thread.start();
        System.out.println("[3] New thread state : " + thread.getState());

        thread.join();
        System.out.println("[4] New thread state : " + thread.getState());
    }
}
