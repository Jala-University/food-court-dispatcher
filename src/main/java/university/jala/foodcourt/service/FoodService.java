package university.jala.foodcourt.service;

import university.jala.foodcourt.model.Order;
import university.jala.foodcourt.model.OrderType;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 * Processes food orders using LIFO strategy for specific food types.
 */
public class FoodService implements Runnable {
    private static final int MIN_PROCESS_TIME = 700;
    private static final int MAX_PROCESS_TIME = 1200;
    private static final Random RANDOM = new Random();

    private final OrderType serviceType;
    private final BlockingQueue<Order> orderQueue;
    private final Deque<Order> orderStack = new ArrayDeque<>();
    private volatile boolean running = true;

    public FoodService(OrderType serviceType, BlockingQueue<Order> orderQueue) {
        this.serviceType = serviceType;
        this.orderQueue = orderQueue;
    }

    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        try {
            while (running) {
                TimeUnit.MILLISECONDS.sleep(getProcessTime());
                processOrderIfAvailable();
                checkForNewOrders();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    void processOrderIfAvailable() {
        if (!orderStack.isEmpty()) {
            Order order = orderStack.pop();
            System.out.println("[PROCESSED] " + serviceType + " service: " + order);
        }
    }

    void checkForNewOrders() {
        Order order = orderQueue.poll();
        if (order != null && order.getOrderType() == serviceType) {
            orderStack.push(order);
            System.out.println("[ACCEPTED] " + serviceType + " service: " + order);
        } else if (order != null) {
            try {
                orderQueue.put(order);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private int getProcessTime() {
        return RANDOM.nextInt(MAX_PROCESS_TIME - MIN_PROCESS_TIME + 1) + MIN_PROCESS_TIME;
    }

    Deque<Order> getOrderStack() {
        return orderStack;
    }
}