# Individual Writeup - Talal

1. **What changed from the spec, and why?**
   My group originally talked about adding a waiting-time tracker, CSV export, and maybe a GUI, but we decided to keep the project as a console app so we could focus on getting the deque/stack logic, priority ordering, and bad-input handling working properly. Instead of a wait-time tracker or GUI, I added cancelling an order by customer name (`OrderQueue.cancelOrder`) as our stretch goal and combined the waiting list and counts into menu option 5 so the menu stayed simple.

2. **What does "separation of concerns" mean to you after this project?**
   To me, it means each class sticks to its own job. `OrderQueue`, `DrinkOrder`, `Deque`, and `LinkedStack` only manage orders and queue logic (no `Scanner` or `System.out`), `ConsoleView` only handles printing menus/outputs and reading raw input, and `CafeController` connects them and catches invalid input.

3. **Where did keeping the model and view apart pay off?**
   At the start everything was mixed inside `MainLoop`, which made testing painful since I had to manually type inputs into the console every time. Once the model (`OrderQueue`) was split away from `ConsoleView` and `CafeController`, I could write JUnit tests directly on the queue, stack, and deque (`OrderQueueTest`, `DLinkedDequeTest`, `LinkedStackTest`) and test controller methods by passing a `Scanner` with test text. It also made adding `cancelOrder` and updating option 5 much easier because `OrderQueue` did not depend on how the console menu was formatted.

4. **What did adding your D4 feature reveal about your design, and what would you draw differently if you started over?**
   Adding priority ordering (`addPriority`) and `cancelOrder` showed me that storing all waiting orders in one `Deque` makes mid-queue operations awkward, because you have to pop items onto a `LinkedStack` and push them back just to insert behind existing priority orders or remove a name from the middle. If I started over, I would design `OrderQueue` with two separate queues (one for priority orders and one for regular orders) so priority inserts go straight to the back of the priority queue without moving items back and forth.

5. **Where did MVC feel like overhead, and how did you handle it?**
   For simple features like showing counts, peeking, or changing a menu option, having to update `OrderQueue`, `ConsoleView`, and `CafeController` for a small printout felt like extra boilerplate. Input validation also overlapped a bit between `CafeController` and `DrinkOrder`. I handled it by keeping the checks in `DrinkOrder` (`checkName`, `checkDrink`, `checkSize`) static so the controller could reuse them, and by reusing `askName()` and `ConsoleView.showOrderList()` for `handleCancel` and option 5 instead of writing duplicate code.

6. **How did your approach to using GenAI shift across all three projects?**
   Early on I mostly used class notes and occasionally asked GenAI for syntax or structure ideas. By Project 3, after the main MVC classes, `Deque`, and `LinkedStack` were already built, I mainly used GenAI near the end to review what was missing against the rubric, help draft `cancelOrder` and extra JUnit tests (`LinkedStackTest` and `CafeControllerTest`), and clean up `README.md`. I still checked and ran everything myself in Eclipse to make sure it actually matched the code.
