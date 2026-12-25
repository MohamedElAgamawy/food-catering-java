package catering;

import java.util.List;

/** Loyalty customers get a drink and two appetizers free with every order. */
public final class LoyaltyCustomer extends Customer {
    @Override
    protected List<FoodItem> freeItems() {
        return List.of(Menu.find("Mango juice").free(), Menu.find("Fries").free(), Menu.find("Onion Rings").free());
    }
}
