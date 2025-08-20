package org.example;


public class Main {
    public static void main(String[] args) {
        BlockingQueue<Integer> queue = new BlockingQueue<>();
        Thread producer = new Thread(()-> {
            for (int i = 0; i <= 5; i++) {
                try {
                    queue.enqueue(i);
                    System.out.println("Произведено " + i + queue.showSizeQueue() );
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        Thread consumer = new Thread(()-> {
            for (int i = 0; i <= 5; i++) {
                try {
                    int item = queue.dequeue();
                    System.out.println("Потреблено " + item + queue.showSizeQueue() );
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        producer.start();
        consumer.start();
    }
}