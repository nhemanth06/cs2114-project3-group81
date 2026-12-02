import static org.junit.jupiter.api.Assertions.*;

import java.util.EmptyStackException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for LinkedStack.
 */
class LinkedStackTest
{
    private LinkedStack<String> stack;

    @BeforeEach
    void setUp() {
        stack = new LinkedStack<String>();
    }


    @Test
    void newStackIsEmpty() {
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }


    @Test
    void pushPopAndPeekFollowLifoOrder() {
        stack.push("A");
        stack.push("B");
        assertEquals(2, stack.size());
        assertEquals("B", stack.peek());
        assertEquals("B", stack.pop());
        assertEquals("A", stack.pop());
        assertTrue(stack.isEmpty());
    }


    @Test
    void popAndPeekOnEmptyThrow() {
        assertThrows(EmptyStackException.class, () -> stack.peek());
        assertThrows(EmptyStackException.class, () -> stack.pop());
    }


    @Test
    void clearEmptiesStack() {
        stack.push("A");
        stack.push("B");
        stack.clear();
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }
}
