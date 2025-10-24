package com.manavmehta.concurrency;

import static com.manavmehta.concurrency.Utils.currThreadName;
import static com.manavmehta.concurrency.Utils.print;

public class MyRunnable implements Runnable{
    @Override
    public void run(){
        print("RUNNING as runnable in thread " + currThreadName());
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            print(String.valueOf(e));
        }
    }
}
