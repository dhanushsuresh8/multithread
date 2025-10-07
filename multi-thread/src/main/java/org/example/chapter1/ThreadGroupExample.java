package org.example.chapter1;

public class ThreadGroupExample {
    public static void main(String[] args) throws InterruptedException {
        ThreadGroup parentGroup = new ThreadGroup("ParentGroup");
        ThreadGroup subGroup = new ThreadGroup(parentGroup, "SubGroup");
        System.out.println("Parent for the group " + parentGroup.getName() + ": " + parentGroup.getParent().getName());
        System.out.println("Parent for the group " + subGroup.getName()  + ": " + subGroup.getParent().getName());

        Thread thread1 = new Thread(subGroup, new MyThread(5) , "Thread1");
        Thread thread2 = new Thread(subGroup, new MyThread(10) , "Thread2");
        Thread thread3 = new Thread(subGroup, new MyThread(20) , "Thread3");

        subGroup.setMaxPriority(7);
        thread1.setPriority(Thread.MAX_PRIORITY);
        thread2.setPriority(Thread.NORM_PRIORITY);
        thread3.setPriority(Thread.MIN_PRIORITY);

        System.out.println("Thread 1 priority: " + thread1.getPriority());
        System.out.println("Thread 2 priority: " + thread2.getPriority());
        System.out.println("Thread 3 priority: " + thread3.getPriority());

        thread1.start();
        thread2.start();
        thread3.start();

        Thread.sleep(3000);
//        subGroup.interrupt();
        parentGroup.interrupt();

    }

    static class MyThread implements Runnable {
        private final int waitTimeInSeconds;

        public MyThread(int waitTimeInSeconds) {
            this.waitTimeInSeconds = waitTimeInSeconds;
        }

        @Override
        public void run() {
            for (int i = 0; i < waitTimeInSeconds; i++) {
                try {
                    System.out.println(Thread.currentThread().getName() + " Executing");
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println("Thread " + Thread.currentThread().getName() + " interrupted");
                    return;
                }
            }
        }
    }
}
