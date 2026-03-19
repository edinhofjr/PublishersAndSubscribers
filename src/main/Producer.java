package main;

import java.util.Collection;

public class Producer extends Thread {
    private Collection<Integer> buffer;
    private Behavior producingBehavior;

    public Producer(Behavior producingBehavior) {
        this.producingBehavior = producingBehavior;
    }

    public void setBuffer(Collection<Integer> buffer) {
        this.buffer = buffer;
    }

    public void startProducing() {
        if (buffer == null) {
            throw new IllegalStateException("Buffer is not set");
        }

        if (producingBehavior == null) {
            throw new IllegalStateException("Producing behavior is not set");
        }

        while (true) {
            buffer.add(producingBehavior.execute());
        
            try {
                Thread.sleep((int) (Math.random() * 1000));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            };
        }
    }

    public void setProducingBehavior(Behavior producingBehavior) {
        this.producingBehavior = producingBehavior;
    }
    
    @Override
    public void run() {
        startProducing();
    }
}
