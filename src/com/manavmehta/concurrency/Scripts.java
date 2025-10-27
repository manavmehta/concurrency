package com.manavmehta.concurrency;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static com.manavmehta.concurrency.Utils.print;

public class Scripts {
    public static void learnSynchronized() throws InterruptedException {
        var c = new Counter();
        var t1 = new AtomicCounter(c);
        var t2 = new AtomicCounter(c);

        long startTime = System.nanoTime();

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        long endTime = System.nanoTime();
        long duration = (long) ((endTime - startTime)/1_000.0);

        print("viaSynchronized");
        print("Final count: " + c.get());
        print("Total time taken: " + duration + " micro seconds");
    }

    public static void learnLocks() throws InterruptedException {
        var account = new BankAccount();

        var task = new Runnable() {
            @Override
            public void run() {
                account.withdraw(50);
            }
        };

        var t1 = new Thread(task);
        var t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        print(String.valueOf(account.getBalance()));
    }

    public static void learnReEntrant() throws InterruptedException {
        var re = new ReEntrantExample();

        var runnable = new Runnable() {
            @Override
            public void run() {
                re.outer();
            }
        };
        var t1 = new Thread(runnable);
        var t2 = new Thread(runnable);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }

    public static void compareLoopAndStream() throws InterruptedException {
        var list = new ArrayList<Integer>();
        for (var i=0; i<1000000; i++) {
            list.add(i);
        }

        long startTime = System.nanoTime();
        runLoop(list);
        long endTime = System.nanoTime();
        long duration = (long) ((endTime - startTime)/1_000.0);
        print("Loop time: " + duration + " micro seconds");

        startTime = System.nanoTime();
        runStream(list);
        endTime = System.nanoTime();
        duration = (long) ((endTime - startTime)/1_000.0);
        print("Stream time: " + duration + " micro seconds");

    }

    public static void runLoop(ArrayList<Integer> list) throws InterruptedException {
        for (var i=0; i<list.size(); i++){
            list.set(i, increment(list.get(i)));
        }
    }

    public static void runStream(ArrayList<Integer> list) {
        var _ = list.stream().parallel().map(x -> {
            try {
                return increment(x);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }).toList();
    }

    public static  Integer increment(Integer i) throws InterruptedException {
        Thread.sleep(Duration.ofNanos(10));
        return i + 1;
    }
}
