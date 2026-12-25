package catering;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertThrows;
import static org.testng.Assert.assertTrue;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.testng.annotations.Test;

public class CateringTest {
    private static final LocalDate TODAY = LocalDate.of(2026, 1, 30);

    private static List<FoodItem> cart(String... names) {
        return new ArrayList<>(List.of(names).stream().map(Menu::find).toList());
    }

    @Test
    public void guestPaysTwentyPercentLess() {
        var order = new Guest().order(2, "Giza", cart("Mango juice", "Fries", "Beef Burger", "Cheesecake"), TODAY);
        assertEquals(order.total(), 152);
        assertEquals(order.toPay(), 121.6, 0.001);
    }

    @Test
    public void loyaltyCustomerGetsThreeFreeItems() {
        var order = new LoyaltyCustomer().order(3, "Cairo", cart("Pepsi", "Shrimp Konafa", "Chicken Piccata", "Oreo Madness"), TODAY);
        assertEquals(order.items().size(), 7);
        assertEquals(order.toPay(), 243, 0.001);
    }

    @Test(description = "Bug in version 1: the second order also charged for the first (350 instead of 198)")
    public void secondOrderHasItsOwnTotal() {
        var guest = new Guest();
        guest.order(2, "Giza", cart("Mango juice", "Fries", "Beef Burger", "Cheesecake"), TODAY);
        assertEquals(guest.order(4, "Giza", cart("Red Bull", "Mini Hawawshi", "Pizza", "Ice Cream"), TODAY).total(), 198);
    }

    @Test(description = "Bug in version 1: extra items were free")
    public void extraItemIsAddedToTheTotal() {
        var order = new Guest().order(2, "Giza", cart("Beef Burger"), TODAY);
        order.add(Menu.find("Water"));
        assertEquals(order.total(), 67);
    }

    @Test(description = "Bug in version 1: emptying the cart also emptied orders already placed")
    public void emptyingTheCartKeepsTheOrder() {
        var cart = cart("Pizza");
        var order = new Guest().order(2, "Giza", cart, TODAY);
        cart.clear();
        assertEquals(order.items().size(), 1);
    }

    @Test(description = "Bug in version 1: an order from the same day of another month could be cancelled")
    public void ordersCanBeCancelledOnlyOnTheSameDate() {
        var guest = new Guest();
        var order = guest.order(2, "Giza", cart("Pizza"), TODAY);
        assertFalse(guest.cancel(order.number(), TODAY.plusMonths(2)));
        assertTrue(guest.cancel(order.number(), TODAY));
        assertTrue(guest.orders().isEmpty());
    }

    @Test
    public void deliveryDateCrossesTheEndOfTheMonth() {
        var order = new Guest().order(3, "Giza", cart("Pizza"), TODAY);
        assertEquals(order.deliveryDate(), LocalDate.of(2026, 2, 2));
    }

    @Test
    public void incompleteOrdersAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> new Guest().order(1, " ", cart("Pizza"), TODAY));
        assertThrows(IllegalArgumentException.class, () -> new LoyaltyCustomer().order(1, "Cairo", List.of(), TODAY));
    }
}
