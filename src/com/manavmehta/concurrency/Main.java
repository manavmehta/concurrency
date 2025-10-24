package com.manavmehta.concurrency;

import static com.manavmehta.concurrency.Utils.currThreadName;
import static com.manavmehta.concurrency.Utils.print;

public class Main {
    public static void main(String[] args) {
        print(currThreadName());
    }
}