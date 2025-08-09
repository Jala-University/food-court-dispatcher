package university.jala.foodcourt;

import university.jala.foodcourt.model.Order;
import university.jala.foodcourt.model.OrderType;
import university.jala.foodcourt.service.CustomerService;
import university.jala.foodcourt.service.FoodService;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 * Main class to coordinate the food order simulation.
 */
public class Main {
    private static final int SIMULATION_DURATION = 60; // seconds
    private static final BlockingQueue<Order> ORDER_QUEUE = new LinkedBlockingQueue<>();
    private static final ExecutorService EXECUTOR = Executors.newFixedThreadPool(4);

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Food Court Order Dispatcher Simulation ===");

        // Start customer service
        CustomerService customerService = new CustomerService(ORDER_QUEUE);
        EXECUTOR.execute(customerService);

        // Start food services
        for (OrderType type : OrderType.values()) {
            EXECUTOR.execute(new FoodService(type, ORDER_QUEUE));
        }

        // Run simulation
        TimeUnit.SECONDS.sleep(SIMULATION_DURATION);

        // Shutdown services
        customerService.stop();
        EXECUTOR.shutdownNow();

        if (!EXECUTOR.awaitTermination(5, TimeUnit.SECONDS)) {
            System.err.println("Forced shutdown");
        }
        System.out.println("Simulation completed");
    }
}