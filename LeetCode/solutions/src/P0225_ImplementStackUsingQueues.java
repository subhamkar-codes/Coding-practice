import java.util.*;

class MyStack {
    private Queue<Integer> queue;

       public MyStack() {
            queue = new ArrayDeque<>();
       }

       public void push(int x) {
           queue.add(x);
           for (int i = 0; i < queue.size() - 1; i++) {
           int temp = queue.poll();
           queue.offer(temp);
           }
       }

       public int pop() {
           return queue.remove();
       }

       public int top() {
           return queue.peek();
       }

       public boolean empty() {
            if (queue.isEmpty()){
                return true;
            }
            return false;
       }

}

public class P0225_ImplementStackUsingQueues {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        MyStack stack = new MyStack();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println(stack.pop());

        sc.close();
    }
}