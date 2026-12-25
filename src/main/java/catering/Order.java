package catering;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** An order works out its total from its own items, so the total is always up to date. */
public final class Order {
    private final int number;
    private final String address;
    private final LocalDate placedOn;
    private final double discount;
    private final List<FoodItem> items;
    private LocalDate deliveryDate;

    Order(int number, String address, LocalDate placedOn, int deliveryDays, List<FoodItem> items, double discount) {
        if (address == null || address.isBlank()) throw new IllegalArgumentException("Enter a delivery address");
        if (items.isEmpty()) throw new IllegalArgumentException("Choose at least one item");
        this.number = number;
        this.address = address;
        this.placedOn = placedOn;
        this.deliveryDate = placedOn.plusDays(deliveryDays);
        this.discount = discount;
        this.items = new ArrayList<>(items);
    }

    public void add(FoodItem item) {
        items.add(item);
    }

    public void postpone(int days) {
        deliveryDate = deliveryDate.plusDays(days);
    }

    public int total() {
        return items.stream().mapToInt(FoodItem::price).sum();
    }

    public double toPay() {
        return total() * (1 - discount);
    }

    public int number() {
        return number;
    }

    public String address() {
        return address;
    }

    public LocalDate placedOn() {
        return placedOn;
    }

    public LocalDate deliveryDate() {
        return deliveryDate;
    }

    public List<FoodItem> items() {
        return List.copyOf(items);
    }

    @Override
    public String toString() {
        return """
                Order %d
                  Items:    %s
                  Placed:   %s, delivery %s
                  Address:  %s
                  Total:    %d EGP, to pay %.2f EGP""".formatted(number,
                String.join(", ", items.stream().map(FoodItem::name).toList()), placedOn, deliveryDate, address, total(), toPay());
    }
}
