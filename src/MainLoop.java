
import java.util.Scanner;

public class MainLoop {

    public static void main(String[] args) {
        OrderQueue queue = new OrderQueue();
        ConsoleView view = new ConsoleView(new Scanner(System.in));
        CafeController controller = new CafeController(queue, view);
        controller.run();
    }
}
