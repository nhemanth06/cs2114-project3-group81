import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Tests for DrinkOrder.
 */
class DrinkOrderTest
{
    @Test
    void constructorTrimsNameAndNormalizesSize() {
        DrinkOrder order = new DrinkOrder("  Ana  ", "Latte", "m", true);
        assertEquals("Ana", order.getCustName());
        assertEquals("Latte", order.getDrinkName());
        assertEquals("M", order.getSize());
        assertTrue(order.getPriority());
    }


    @Test
    void defaultConstructorCreatesRegularBlackCoffee() {
        DrinkOrder order = new DrinkOrder();
        assertEquals("Customer", order.getCustName());
        assertEquals("Black Coffee", order.getDrinkName());
        assertEquals("M", order.getSize());
        assertFalse(order.getPriority());
    }


    @Test
    void toStringFormatsRegularAndPriorityOrders() {
        DrinkOrder regular = new DrinkOrder("Ben", "Mocha", "L", false);
        DrinkOrder priority = new DrinkOrder("Ana", "Latte", "M", true);

        assertEquals("Ben - L Mocha", regular.toString());
        assertEquals("Ana - M Latte (PRIORITY)", priority.toString());
    }


    @Test
    void invalidNameThrows() {
        assertThrows(IllegalArgumentException.class,
            () -> DrinkOrder.checkName(null));
        assertThrows(IllegalArgumentException.class,
            () -> DrinkOrder.checkName("   "));
        assertThrows(IllegalArgumentException.class,
            () -> DrinkOrder.checkName("a".repeat(51)));
    }


    @Test
    void invalidDrinkOrSizeThrows() {
        assertThrows(IllegalArgumentException.class,
            () -> DrinkOrder.checkDrink(null));
        assertThrows(IllegalArgumentException.class,
            () -> DrinkOrder.checkDrink("Tea"));
        assertThrows(IllegalArgumentException.class,
            () -> DrinkOrder.checkSize(null));
        assertThrows(IllegalArgumentException.class,
            () -> DrinkOrder.checkSize("XL"));
    }
}
