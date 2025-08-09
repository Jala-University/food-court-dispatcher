package university.jala.foodcourt.service;

import org.junit.jupiter.api.Test;
import university.jala.foodcourt.model.Order;
import university.jala.foodcourt.model.OrderType;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import static org.junit.jupiter.api.Assertions.*;

class FoodServiceTest {

    @Test
    void shouldProcessOrdersInLifoOrder() throws InterruptedException {
        // Setup
        BlockingQueue<Order> queue = new LinkedBlockingQueue<>();
        FoodService pizzaService = new FoodService(OrderType.PIZZA, queue);

        // Create test orders
        Order order1 = new Order("c1", OrderType.PIZZA);
        Order order2 = new Order("c2", OrderType.PIZZA);

        // Add orders to queue
        queue.put(order1);
        queue.put(order2);

        // Process orders
        pizzaService.checkForNewOrders();  // Takes order1 from queue -> adds to stack
        pizzaService.checkForNewOrders();  // Takes order2 from queue -> adds to stack

        // Verify stack has orders in LIFO order (order2 on top)
        Deque<Order> stack = pizzaService.getOrderStack();
        assertEquals(2, stack.size());
        assertEquals(order2, stack.peek());  // Last in should be first out

        // Process orders from stack
        pizzaService.processOrderIfAvailable();  // Processes order2 (LIFO)
        pizzaService.processOrderIfAvailable();  // Processes order1

        // Verify stack is empty after processing
        assertTrue(stack.isEmpty());
    }
}