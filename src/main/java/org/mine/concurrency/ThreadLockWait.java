package org.mine.concurrency;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ThreadLockWait {
    Lock lock = new ReentrantLock();
    Condition condition = lock.newCondition();

    int counter = 1;
    int limit = 5;

    public void printOdd() throws InterruptedException {
        lock.lock();
        try {
            while (counter <= limit) {
                if (counter % 2 == 1) {
                    System.out.println(Thread.currentThread().getName() + " " + counter++);
                    condition.signalAll();
                } else {
                    condition.await();
                }
            }
        } finally {
            lock.unlock();
        }
    }

    public void printEven() throws InterruptedException {
        lock.lock();
        try {
            while (counter <= limit) {
                if (counter % 2 == 0) {
                    System.out.println(Thread.currentThread().getName() + " " + counter++);
                    condition.signalAll();
                } else {
                    condition.await();
                }
            }
        } finally {
            lock.unlock();
        }
    }

    Condition oddCondition = lock.newCondition();
    Condition evenCondition = lock.newCondition();

    public void printOddV1() throws InterruptedException {
        lock.lock();
        try {
            while (counter <= limit) {

                while (counter % 2 == 0) {
                    oddCondition.await();   // wait if it's not odd's turn
                }

                if (counter <= limit) {
                    System.out.println(Thread.currentThread().getName() + " " + counter++);
                    evenCondition.signal(); // wake even thread only
                }
            }
        } finally {
            lock.unlock();
        }
    }

    public void printEvenV1() throws InterruptedException {
        lock.lock();
        try {
            while (counter <= limit) {

                while (counter % 2 == 1) {
                    evenCondition.await();  // wait if it's not even's turn
                }

                if (counter <= limit) {
                    System.out.println(Thread.currentThread().getName() + " " + counter++);
                    oddCondition.signal();  // wake odd thread only
                }
            }
        } finally {
            lock.unlock();
        }
    }
}
