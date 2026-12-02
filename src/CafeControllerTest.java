import static org.junit.jupiter.api.Assertions.*;

import java.util.Scanner;
import org.junit.jupiter.api.Test;


class CafeControllerTest
{

    @Test
    void parseChoiceAcceptsNumberInRange() {
        assertEquals(3, CafeController.parseChoice("3", 1, 6));
    }


    @Test
    void parseChoiceAcceptsBothEndsOfTheRange() {
        assertEquals(1, CafeController.parseChoice("1", 1, 6));
        assertEquals(6, CafeController.parseChoice("6", 1, 6));
        assertEquals(0, CafeController.parseChoice("0", 0, 5));
    }


    @Test
    void parseChoiceIgnoresSurroundingSpaces() {
        assertEquals(4, CafeController.parseChoice("  4  ", 0, 5));
    }


    @Test
    void parseChoiceRejectsNonNumbers() {
        assertThrows(IllegalArgumentException.class,
            () -> CafeController.parseChoice("abc", 1, 6));
        assertThrows(IllegalArgumentException.class,
            () -> CafeController.parseChoice("", 1, 6));
        assertThrows(IllegalArgumentException.class,
            () -> CafeController.parseChoice("2.5", 1, 6));
        assertThrows(IllegalArgumentException.class,
            () -> CafeController.parseChoice(null, 1, 6));
    }


    @Test
    void parseChoiceRejectsOutOfRangeNumbers() {
        assertThrows(IllegalArgumentException.class,
            () -> CafeController.parseChoice("0", 1, 6));
        assertThrows(IllegalArgumentException.class,
            () -> CafeController.parseChoice("7", 1, 6));
        assertThrows(IllegalArgumentException.class,
            () -> CafeController.parseChoice("-1", 0, 5));
    }


    @Test
    void handleAddOrderAddsOrdersToQueue() {
        OrderQueue queue = new OrderQueue();
        String input = "Ann\n2\nM\nn\nPat\n5\ns\ny\n";
        CafeController controller =
            new CafeController(queue, new ConsoleView(new Scanner(input)));

        controller.handleAddOrder();
        controller.handleAddOrder();

        assertEquals(2, queue.waitingCount());
        assertEquals("Pat", queue.peek().getCustName());
        assertTrue(queue.peek().getPriority());
    }


    @Test
    void handleAddOrderRepromptsOnInvalidInput() {
        OrderQueue queue = new OrderQueue();
        String input = "\nAnn\n99\n2\nXL\nm\nmaybe\nn\n";
        CafeController controller =
            new CafeController(queue, new ConsoleView(new Scanner(input)));

        controller.handleAddOrder();

        assertEquals(1, queue.waitingCount());
        assertEquals("Ann - M Latte", queue.peek().toString());
    }


    @Test
    void runHandlesMenuActionsAndExit() {
        OrderQueue queue = new OrderQueue();
        String input = "1\nAnn\n2\nM\nn\n5\n2\n3\n4\n5\n0\n";
        CafeController controller =
            new CafeController(queue, new ConsoleView(new Scanner(input)));

        controller.run();

        assertEquals(0, queue.waitingCount());
        assertEquals(1, queue.completedCount());
        assertEquals("Ann", queue.getCompleted().get(0).getCustName());
    }


    @Test
    void handleCancelRemovesMatchingOrder() {
        OrderQueue queue = new OrderQueue();
        queue.enqueue(new DrinkOrder("Ann", "Latte", "M", false));
        queue.enqueue(new DrinkOrder("Pat", "Espresso", "S", true));
        CafeController controller =
            new CafeController(queue, new ConsoleView(new Scanner("ann\n")));

        controller.handleCancel();

        assertEquals(1, queue.waitingCount());
        assertEquals(0, queue.completedCount());
        assertEquals("Pat", queue.peek().getCustName());
    }


    @Test
    void handleCancelWhenEmptyDoesNothing() {
        OrderQueue queue = new OrderQueue();
        CafeController controller =
            new CafeController(queue, new ConsoleView(new Scanner("")));

        controller.handleCancel();

        assertTrue(queue.isEmpty());
    }
}
