package org.example;


import java.util.LinkedList;
import java.util.Queue;

public class BlockingQueue<T> {
    Queue<T> queue = new LinkedList<>();


    public synchronized void enqueue(T item) throws InterruptedException {
        queue.add(item);
        notifyAll();
    }
     public synchronized T dequeue() throws InterruptedException {
         while (queue.isEmpty()) {
             wait();
         }
         T item = queue.remove();
             notifyAll();
             return item;
     }
    public synchronized int showSizeQueue() {
        return queue.size();
    }
}
