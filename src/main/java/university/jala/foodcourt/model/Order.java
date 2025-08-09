package university.jala.foodcourt.model;

/**
 * Represents a customer's food order.
 */
public class Order {
    private final String customerId;
    private final OrderType orderType;

    public Order(String customerId, OrderType orderType) {
        this.customerId = customerId;
        this.orderType = orderType;
    }

    public String getCustomerId() {
        return customerId;
    }

    public OrderType getOrderType() {
        return orderType;
    }

    @Override
    public String toString() {
        return "Customer " + customerId + " - " + orderType;
    }
}