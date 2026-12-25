import java.util.*;

class MyQueue {
        private ArrayDeque<Integer> stack;
        private ArrayDeque<Integer> stack2;
    public MyQueue() {
        stack = new ArrayDeque<>();
        stack2 = new ArrayDeque<>();
    }

    public void push(int x) {
        stack.push(x);
    }

    public int pop() {
        if (stack2.isEmpty()){
            int run = stack.size();
            for (int i = 0; i < run ; i++) {
            int temp = stack.pop();
            stack2.push(temp);
            }
        }
        return stack2.pop();
    }

    public int peek() {
        if (stack2.isEmpty()) {
            int run = stack.size();
            for (int i = 0; i < run; i++) {
                int temp = stack.pop();
                stack2.push(temp);
            }
            return stack2.peek();
        }
        return stack2.peek();
    }

    public boolean empty() {
        if (stack.isEmpty() && stack2.isEmpty()){
            return true;
        }
        return false;
    }
}

public class P0232_ImplementQueueUsingStacks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        MyQueue queue = new MyQueue();

        System.out.println("Enter number of operations:");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("1. Push  2. Pop  3. Peek  4. Empty");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value: ");
                    int value = sc.nextInt();
                    queue.push(value);
                    break;

                case 2:
                    System.out.println("Popped: " + queue.pop());
                    break;

                case 3:
                    System.out.println("Front: " + queue.peek());
                    break;

                case 4:
                    System.out.println("Empty: " + queue.empty());
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}