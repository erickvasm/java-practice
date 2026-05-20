package com.me.hilos;

import java.util.concurrent.locks.ReentrantLock;
import lombok.AllArgsConstructor;

import static java.lang.IO.println;

@AllArgsConstructor
public class Product {

    private String name;
    private int quantityAvailable;
    private final ReentrantLock lock = new ReentrantLock();

    public synchronized void reserve(int quantity) {
        if (quantityAvailable >= quantity) {
            println("Reserve " + quantity + " of the product " + name);
            quantityAvailable -= quantity;
            println("Reserve successfully. Available quantity: " + quantityAvailable);
        } else {
            println("Error: There is not enough available quantity of " + name);
            throw new RuntimeException("Not enough quantity available");
        }
    }

    // INFO: Better option
    public void reserveOptionTwo(int quantity) {
        lock.lock();
        try {
            if (quantityAvailable >= quantity) {
                quantityAvailable -= quantity;
                println("Reserved " + quantity + " of " + name + ". Remaining: " + quantityAvailable);
            } else {
                println("Not enough quantity available for " + name + ". Requested: " + quantity + ", Available: " + quantityAvailable);
            }
        } finally {
            lock.unlock();
        }
    }
}
