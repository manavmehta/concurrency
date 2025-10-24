package com.manavmehta.concurrency;

public class Utils {
    public static void print(String message){
        System.out.println(message);
    }

    public static String currThreadName() {
        return Thread.currentThread().getName();
    }
}
