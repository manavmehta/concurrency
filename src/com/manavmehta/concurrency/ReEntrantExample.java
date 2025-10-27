package com.manavmehta.concurrency;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import static com.manavmehta.concurrency.Utils.currThreadName;
import static com.manavmehta.concurrency.Utils.print;

public class ReEntrantExample {
    // fair = true says lock allocation will be FIFO
    private final Lock lock = new ReentrantLock(true);

    public void outer(){
        lock.lock();
        try{
            print(currThreadName() + " is running outer");
            Thread.sleep(2000);
            inner();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }

    public void inner(){
        lock.lock();
        try{
            print(currThreadName() + " is running inner");
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }


}
