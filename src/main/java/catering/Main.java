package catering;

import java.time.LocalDate;
import java.util.List;

/** Prints the menu, then places the same orders as the first version. */
public class Main {
    public static void main(String[] args) {
        System.out.printf("%-16s %-10s %8s %7s%n", "Name", "Category", "Calories", "Price");
        Menu.ITEMS.forEach(i -> System.out.printf("%-16s %-10s %8d %7d%n", i.name(), i.category(), i.calories(), i.price()));

        var today = LocalDate.now();
        var guest = new Guest();
        var first = guest.order(2, "1 Sample Street, Giza", cart("Mango juice", "Fries", "Beef Burger", "Cheesecake"), today);
        first.add(Menu.find("Water"));
        var second = guest.order(4, "1 Sample Street, Giza", cart("Red Bull", "Mini Hawawshi", "Pizza", "Ice Cream"), today);
        System.out.println("\nGuest\n" + first + "\n" + second);
        System.out.println("Order " + second.number() + (guest.cancel(second.number(), today) ? " cancelled" : " can't be cancelled"));

        var member = new LoyaltyCustomer().order(3, "27 Sample Street, Cairo", cart("Pepsi", "Shrimp Konafa", "Chicken Piccata", "Oreo Madness"), today);
        member.postpone(2);
        System.out.println("\nLoyalty customer\n" + member);
    }

    private static List<FoodItem> cart(String... names) {
        return List.of(names).stream().map(Menu::find).toList();
    }
}
