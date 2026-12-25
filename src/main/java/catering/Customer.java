package catering;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Rules every customer shares. Each kind of customer has its own discount and free items. */
public abstract sealed class Customer permits Guest, LoyaltyCustomer {
    private static int nextNumber = 1;
    private final List<Order> orders = new ArrayList<>();

    protected double discount() {
        return 0;
    }

    protected List<FoodItem> freeItems() {
        return List.of();
    }

    public Order order(int deliveryDays, String address, List<FoodItem> cart, LocalDate today) {
        if (cart.isEmpty()) throw new IllegalArgumentException("Choose at least one item");
        var items = new ArrayList<>(cart);
        items.addAll(freeItems());
        var order = new Order(nextNumber++, address, today, deliveryDays, items, discount());
        orders.add(order);
        return order;
    }

    /** An order can be cancelled only on the day it was placed. */
    public boolean cancel(int number, LocalDate today) {
        return orders.removeIf(o -> o.number() == number && o.placedOn().equals(today));
    }

    public List<Order> orders() {
        return List.copyOf(orders);
    }
}
