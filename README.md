# CS 2114 Project 3 - Cafe Order Queue (Final Build)

A console-based cafe order system using a doubly linked deque and linked stack with clean Model-View-Controller separation.

## Features Implemented
- **MVP:** Add drink orders, peek at the next order, complete orders in service order, view completed orders, and view waiting/completed counts along with waiting orders.
- **D4 Change Feature (Priority Ordering):** Priority orders are placed ahead of regular orders while keeping FIFO order within both priority and regular orders (`OrderQueue.addPriority`).
- **Stretch Goal (Cancel Order by Name):** Customers can cancel a waiting order by name without disturbing the rest of the queue (`OrderQueue.cancelOrder`).
- **Bad Input Handling:** Invalid menu numbers, blank or over-50-character names, invalid sizes, invalid `y/n` inputs, and empty-queue actions are caught and re-prompted without crashing.

## How to Compile and Run (in Eclipse)
- **Compile:** Open the project in Eclipse (**Project → Build Automatically** compiles `.java` files on save, or use **Project → Build All**).
- **Run the program:** Right-click `MainLoop.java` → **Run As** → **Java Application**.
- **Run all JUnit tests:** Right-click the `src` folder (or any `*Test.java` file: `CafeControllerTest`, `DLinkedDequeTest`, `LinkedStackTest`, `OrderQueueTest`) → **Run As** → **JUnit Test**.

## Menu Commands
- `1` - Add an order
- `2` - See the next order
- `3` - Complete the next order
- `4` - See completed orders
- `5` - See waiting orders & counts
- `6` - Cancel an order by customer name
- `0` - Exit

## Final Attribution Table

<table>
  <thead>
    <tr>
      <th>File / Class</th>
      <th>Owner(s)</th>
      <th>Contribution</th>
    </tr>
  </thead>
  <tbody>
    <tr><td><code>CafeController.java</code></td><td>Richard, Talal, Aidan</td><td>Initial MVC controller (Richard); updated menu options, combined counts/waiting, and <code>handleCancel</code> (Talal); menu review (Aidan)</td></tr>
    <tr><td><code>CafeControllerTest.java</code></td><td>Richard, Talal</td><td><code>parseChoice</code> tests (Richard); <code>handleCancel</code> and menu-flow tests (Talal)</td></tr>
    <tr><td><code>ConsoleView.java</code></td><td>Richard</td><td>Console menus, prompts, and formatted order output</td></tr>
    <tr><td><code>Deque.java</code></td><td>Hemanth</td><td>Concrete doubly linked deque operations and <code>toList()</code> snapshot</td></tr>
    <tr><td><code>DequeInterface.java</code></td><td>Hemanth, Aidan</td><td>Deque ADT interface</td></tr>
    <tr><td><code>DLinkedDeque.java</code></td><td>Hemanth, Richard</td><td>Abstract doubly linked deque base class and <code>DLNode</code></td></tr>
    <tr><td><code>DLinkedDequeTest.java</code></td><td>Richard, Aidan</td><td>JUnit tests for deque operations, edge cases, and <code>clear()</code></td></tr>
    <tr><td><code>DrinkOrder.java</code></td><td>Hemanth, Richard</td><td>Order fields, formatting, and validation (<code>checkName</code>, <code>checkDrink</code>, <code>checkSize</code>)</td></tr>
    <tr><td><code>EmptyQueueException.java</code></td><td>Richard</td><td>Custom runtime exception for empty queue operations</td></tr>
    <tr><td><code>LinkedStack.java</code></td><td>Richard</td><td>Singly linked stack used by <code>OrderQueue</code></td></tr>
    <tr><td><code>LinkedStackTest.java</code></td><td>Talal</td><td>JUnit tests for <code>push</code>, <code>pop</code>, <code>peek</code>, <code>clear</code>, and empty exceptions</td></tr>
    <tr><td><code>MainLoop.java</code></td><td>Hemanth, Richard</td><td>Application entry point (<code>main</code>)</td></tr>
    <tr><td><code>OrderQueue.java</code></td><td>Richard, Talal</td><td>Queue management and priority ordering (Richard); <code>cancelOrder</code> by name (Talal)</td></tr>
    <tr><td><code>OrderQueueTest.java</code></td><td>Richard, Aidan, Talal</td><td>Queue and priority tests (Richard, Aidan); <code>cancelOrder</code> tests (Talal)</td></tr>
    <tr><td><code>StackInterface.java</code></td><td>Richard</td><td>Stack ADT interface</td></tr>
    <tr><td><code>README.md</code></td><td>Talal, everyone</td><td>Build/test instructions, attribution table, and GenAI note</td></tr>
  </tbody>
</table>

## GenAI Usage Note (Since D4)
Since D4, we used GenAI lightly as a review and testing helper after the team built the core MVC classes and queue logic, mainly to spot minor cleanup items, assist with drafting the cancel-order-by-name feature and extra JUnit tests, and organize this README. The team designed the menu flow, reviewed all changes, and tested everything in Eclipse.
