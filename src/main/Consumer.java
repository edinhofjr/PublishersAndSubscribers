package main;

import java.util.Queue;

public class Consumer extends Thread {
    public Queue<Integer> buffer;

    public void setBuffer(Queue<Integer> buffer) {
        this.buffer = buffer;
    }

    public void startConsuming() {
        if (buffer == null) {
            throw new IllegalStateException("Buffer is not set");
        }

        while (true) {
            if (!buffer.isEmpty()) {
                buffer.poll();
            }

            try {
                Thread.sleep((int) (Math.random() * 1000));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    @Override
    public void run() {
        startConsuming();
    }
}
