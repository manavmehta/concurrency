package com.manavmehta.concurrency;

public class Counter {
    private int count = 0;

    public void increment() {
        this.count++;
    }

    public int get() {
        return this.count;
    }
}
