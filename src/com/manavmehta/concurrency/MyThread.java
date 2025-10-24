package com.manavmehta.concurrency;

import static com.manavmehta.concurrency.Utils.currThreadName;
import static com.manavmehta.concurrency.Utils.print;

public class MyThread extends Thread {
    @Override
    public void run(){
        print("RUNNING as thread " + currThreadName());
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            print(String.valueOf(e));
        }
    }
}
