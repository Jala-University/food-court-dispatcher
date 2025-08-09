package university.jala.foodcourt.service;

import university.jala.foodcourt.model.Order;
import university.jala.foodcourt.model.OrderType;

import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 * Generates customer orders at random intervals.
 */
public class CustomerService implements Runnable {
    private static final int MIN_INTERVAL = 500;
    private static final int MAX_INTERVAL = 1000;
    private static final Random RANDOM = new Random();
    private static int customerCounter = 1;

    private final BlockingQueue<Order> orderQueue;
    private volatile boolean running = true;

    public CustomerService(BlockingQueue<Order> orderQueue) {
        this.orderQueue = orderQueue;
    }

    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        try {
            while (running) {
                TimeUnit.MILLISECONDS.sleep(getRandomInterval());
                Order order = generateOrder();
                System.out.println("[NEW] " + order);
                orderQueue.put(order);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private Order generateOrder() {
        String customerId = "c" + customerCounter++;
        OrderType type = OrderType.values()[RANDOM.nextInt(OrderType.values().length)];
        return new Order(customerId, type);
    }

    private int getRandomInterval() {
        return RANDOM.nextInt(MAX_INTERVAL - MIN_INTERVAL + 1) + MIN_INTERVAL;
    }
}