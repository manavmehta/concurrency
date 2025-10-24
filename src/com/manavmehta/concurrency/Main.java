package com.manavmehta.concurrency;

import static com.manavmehta.concurrency.Utils.print;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        var t1 = new MyThread();
        var t2 = new Thread(new MyRunnable());
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        print("All finished");
    }
}