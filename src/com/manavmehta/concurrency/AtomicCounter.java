package com.manavmehta.concurrency;

public class AtomicCounter extends Thread {
    private final Counter counter;

    AtomicCounter(Counter counter) {
        this.counter = counter;
    }

    public void incrementSynchronized() {
        synchronized (counter) {
            counter.increment();
        }
    }

    public int get() {
        synchronized (counter) {
            return counter.get();
        }
    }

    @Override
    public void run() {
        for (int i = 0; i < 2000; i++) {
            incrementSynchronized();
        }
    }
}