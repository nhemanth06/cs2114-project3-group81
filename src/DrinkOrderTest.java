import student.TestCase;

public class DrinkOrderTest extends TestCase {
    private DrinkOrder order1;
    private DrinkOrder order2;
    private DrinkOrder order3;
    
    public void setUp() {
        order1 = new DrinkOrder("Jason", "Black Coffee", "M", true);
        order2 = new DrinkOrder();
    }
    
    public void testCheckName() {
        Exception exception1 = null;
        try {
            order3 = new DrinkOrder(null, "Black Coffee", "M", true);
        }
        catch (IllegalArgumentException e) {
            exception1 = e;
        }
        assertNotNull(exception1);
        Exception exception2 = null;
        try {
            order3 = new DrinkOrder("JacobJacobJacobJacobJacobJacobJacobJacobJacobJacobJacobJacobJacobJacob", "Black Coffee", "M", true);
        }
        catch (IllegalArgumentException e) {
            exception2 = e;
        }
        assertNotNull(exception2);
        Exception exception3 = null;
        try {
            order3 = new DrinkOrder("Jacob", "Black Coffee", "M", true);
        }
        catch (IllegalArgumentException e) {
            exception3 = e;
        }
        assertNull(exception3);
    }
    
    public void testCheckDrink() {
        Exception exception1 = null;
        try {
            order3 = new DrinkOrder("Jason", "Slurp Juice", "M", true);
        }
        catch (IllegalArgumentException e) {
            exception1 = e;
        }
        assertNotNull(exception1);
        Exception exception2 = null;
        try {
            order3 = new DrinkOrder("Jason", "Latte", "M", true);
        }
        catch (IllegalArgumentException e) {
            exception2 = e;
        }
        assertNull(exception2);
    }
    
    public void testCheckSize() {
        Exception exception1 = null;
        try {
            order3 = new DrinkOrder("Jason", "Black Coffee", "Extra Grande", true);
        }
        catch (IllegalArgumentException e) {
            exception1 = e;
        }
        assertNotNull(exception1);
        Exception exception2 = null;
        try {
            order3 = new DrinkOrder("Jason", "Latte", "M", true);
        }
        catch (IllegalArgumentException e) {
            exception2 = e;
        }
        assertNull(exception2);
    }
    
    public void testGetCustName() {
        assertEquals("Jason", order1.getCustName());
        assertEquals("Customer", order2.getCustName());
    }
    
    public void testGetDrinkName() {
        assertEquals("Black Coffee", order1.getDrinkName());
        assertEquals("Black Coffee", order2.getDrinkName());
    }
    
    public void testGetSize() {
        assertEquals("M", order1.getSize());
        assertEquals("M", order1.getSize());
    }
    
    public void testGetPriority() {
        assertTrue(order1.getPriority());
        assertFalse(order2.getPriority());
    }
    
    public void testToString() {
        assertEquals("Jason - M Black Coffee (PRIORITY)", order1.toString());
        assertEquals("Customer - M Black Coffee", order2.toString());
    }
}
