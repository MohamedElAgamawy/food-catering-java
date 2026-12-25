package catering;

/** One dish or drink on the menu. Prices are in Egyptian pounds. */
public record FoodItem(String name, String category, int calories, int price, int portion) {
    public FoodItem {
        if (name.isBlank() || price < 0) throw new IllegalArgumentException("A menu item needs a name and a price");
    }

    FoodItem free() {
        return new FoodItem(name, category, calories, 0, portion);
    }
}
