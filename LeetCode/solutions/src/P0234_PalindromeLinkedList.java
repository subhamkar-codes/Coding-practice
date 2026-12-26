
import java.util.*;

class ListNode234 {
    int val;
    ListNode234 next;

    ListNode234(int val) {
        this.val = val;
    }
}

class Solution234 {
    public boolean isPalindrome(ListNode234 head) {

        if (head == null || head.next == null) {
            return true;
        }

        ListNode234 fast = head;
        ListNode234 slow = head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }

        ListNode234 prev = null;

        while (slow != null) {
            ListNode234 next = slow.next;
            slow.next = prev;
            prev = slow;
            slow = next;
        }
        ListNode234 first = head;

        while (prev != null) {
            if (first.val != prev.val) {
                return false;
            }

            first = first.next;
            prev = prev.next;
        }

        return true;
    }
}

public class P0234_PalindromeLinkedList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ListNode234 head = null;
        ListNode234 tail = null;

        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            ListNode234 node = new ListNode234(value);

            if (head == null) {
                head = node;
                tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
        }

        Solution234 solution = new Solution234();
        System.out.println(solution.isPalindrome(head));

        sc.close();
    }
}
