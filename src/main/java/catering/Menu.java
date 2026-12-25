package catering;

import java.util.List;

public final class Menu {
    public static final List<FoodItem> ITEMS = List.of(
            new FoodItem("Fries", "appetizer", 312, 20, 2),
            new FoodItem("Onion Rings", "appetizer", 411, 27, 1),
            new FoodItem("Mini Hawawshi", "appetizer", 399, 58, 1),
            new FoodItem("Shrimp Konafa", "appetizer", 206, 79, 2),
            new FoodItem("Grilled Chicken", "main dish", 226, 80, 1),
            new FoodItem("Beef Burger", "main dish", 295, 60, 1),
            new FoodItem("Chicken Piccata", "main dish", 389, 90, 1),
            new FoodItem("Meat Lasagna", "main dish", 135, 70, 1),
            new FoodItem("Pizza", "main dish", 266, 85, 2),
            new FoodItem("Cheesecake", "dessert", 321, 52, 1),
            new FoodItem("Om Ali", "dessert", 317, 30, 1),
            new FoodItem("Brownies", "dessert", 466, 58, 2),
            new FoodItem("Ice Cream", "dessert", 207, 25, 1),
            new FoodItem("Oreo Madness", "dessert", 520, 64, 1),
            new FoodItem("Pepsi", "drink", 150, 10, 1),
            new FoodItem("Mango juice", "drink", 128, 20, 1),
            new FoodItem("Red Bull", "drink", 45, 30, 1),
            new FoodItem("Coffee", "drink", 0, 12, 1),
            new FoodItem("Water", "drink", 30, 7, 4));

    private Menu() {
    }

    public static FoodItem find(String name) {
        return ITEMS.stream().filter(i -> i.name().equalsIgnoreCase(name)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Not on the menu: " + name));
    }
}
