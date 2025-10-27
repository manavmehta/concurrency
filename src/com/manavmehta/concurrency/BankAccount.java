package com.manavmehta.concurrency;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import static com.manavmehta.concurrency.Utils.currThreadName;
import static com.manavmehta.concurrency.Utils.print;

public class BankAccount {
    private int balance = 100;

    private final Lock lock = new ReentrantLock();

    /*
        This method uses locks which can be timed out to avoid deadlocks
     */
    public void withdraw(int amount) {
        print(currThreadName() + " attempting to withdraw " + amount);
        try {
            if (lock.tryLock(4000, TimeUnit.MILLISECONDS)) {
                if (this.balance >= amount){
                    try {
                        Thread.sleep(5000);
                        balance -= amount;
                        print(currThreadName() + " withdrew " + amount);
                    }
                    catch (InterruptedException e) {
                        print(String.valueOf(e));
                    }
                    finally {
                        lock.unlock();
                    }
                }
                else{
                    print("LOW BALANCE!");
                }
            }
            else {
                print(currThreadName() + " timed-out");
            }
        } catch (InterruptedException e) {
            print(String.valueOf(e));
        }
    }

    public int getBalance() {
        return this.balance;
    }
}
