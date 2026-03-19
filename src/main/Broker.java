package main;

import java.util.ArrayList;
import java.util.concurrent.ArrayBlockingQueue;

public class Broker {
    private final ArrayBlockingQueue<Integer> queue;
    private final ArrayList<Producer> producers = new ArrayList<>();
    private final ArrayList<Consumer> consumers = new ArrayList<>();
    
    public Broker() {
        this.queue = new ArrayBlockingQueue<>(100);
    }

    public void debug() {
        Object[] array = queue.toArray();
        System.out.println("Current queue: " + java.util.Arrays.toString(array));
    }
    
    public void RegisterProducer(Producer producer) {
        producers.add(producer);
        producer.setBuffer(queue);
    }

    public void RegisterConsumer(Consumer consumer) {
        consumers.add(consumer);
        consumer.setBuffer(queue);
    }

    public void start() {
        for (Producer producer : producers) {
            new Thread(producer::startProducing).start();
        }

        for (Consumer consumer : consumers) {
            new Thread(consumer::startConsuming).start();
        }

        while (true) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }

            debug();
        }
    }
}
