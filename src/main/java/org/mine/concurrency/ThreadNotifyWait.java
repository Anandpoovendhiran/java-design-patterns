package org.mine.concurrency;

public class ThreadNotifyWait {
    int counter = 1;
    int limit = 5;

    public synchronized void printOddNum() throws InterruptedException {
       while(counter<=limit){
           if(counter%2==1) {
               System.out.println("Thread Name:" + Thread.currentThread().getName() + " Counter:: " + counter);
               counter++;
               notifyAll();
           } else {
               wait();
           }
       }
    }

    public synchronized void printEvenNum() throws InterruptedException {
        while(counter<=limit){
            if(counter%2==0) {
                System.out.println("Thread Name:" + Thread.currentThread().getName() + " Counter:: " + counter);
                counter++;
                notifyAll();
            } else {
                wait();
            }
        }
    }
}
