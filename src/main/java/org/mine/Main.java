package org.mine;

import org.mine.concurrency.ThreadLockWait;
import org.mine.concurrency.ThreadNotifyWait;

public class Main {
    public static void main(String[] args) {
       System.out.println("hello world");
//       ThreadNotifyWait thread = new ThreadNotifyWait();
//       Thread thread1 = new Thread(() -> {
//           try {
//               thread.printOddNum();
//           } catch (InterruptedException e) {
//               throw new RuntimeException(e);
//           }
//       });
//       Thread thread2 = new Thread(() -> {
//           try {
//               thread.printEvenNum();
//           } catch (InterruptedException e) {
//               throw new RuntimeException(e);
//           }
//       });
//       thread1.setName("Thread1");
//       thread2.setName("Thread2");
//       thread1.start();
//       thread2.start();

        ThreadLockWait lock = new ThreadLockWait();
        Thread thread3 = new Thread(() -> {
            try {
                lock.printOdd();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Thread thread4 = new Thread(() -> {
            try {
                lock.printEven();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        thread3.setName("Thread3");
        thread4.setName("Thread4");
        thread3.start();
        thread4.start();
    }
}
