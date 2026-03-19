package main;

public class Main {
    public static void main(String[] args) {
        Broker broker = new Broker(); 

        broker.RegisterProducer(new Producer(() -> 1));
        broker.RegisterProducer(new Producer(() -> 3));
        broker.RegisterProducer(new Producer(() -> 2));
        broker.RegisterConsumer(new Consumer());
        broker.start();
    }
}