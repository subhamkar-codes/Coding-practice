
import java.util.Scanner;

class ListNode141 {
    int val;
    ListNode141 next;

    ListNode141(int val) {
        this.val = val;
        this.next = null;
    }
}

class Solution141 {
    public boolean hasCycle(ListNode141 head) {
        if (head == null || head.next == null){
            return false;
        }
        ListNode141 slow = head;
        ListNode141 fast = head;
        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast){
                return true;
            }
        }

        return false;
    }
}

public class P0141_LinkedListCycle {

    static ListNode141 createList(int[] nums, int pos) {
        if (nums.length == 0) {
            return null;
        }

        ListNode141 head = new ListNode141(nums[0]);
        ListNode141 current = head;
        ListNode141 cycleNode = (pos == 0) ? head : null;

        for (int i = 1; i < nums.length; i++) {
            current.next = new ListNode141(nums[i]);
            current = current.next;

            if (i == pos) {
                cycleNode = current;
            }
        }

        if (pos != -1) {
            current.next = cycleNode;
        }

        return head;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter node values:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.print("Enter pos (-1 for no cycle): ");
        int pos = sc.nextInt();

        ListNode141 head = createList(nums, pos);

        Solution141 sol = new Solution141();
        boolean result = sol.hasCycle(head);

        System.out.println("Has Cycle: " + result);

        sc.close();
    }
}
