
import java.util.*;

class ListNode160 {
    int val;
    ListNode160 next;

    ListNode160(int val) {
        this.val = val;
    }
}

class Solution160 {
    public ListNode160 getIntersectionNode(ListNode160 headA, ListNode160 headB) {
        ListNode160 pA = headA;
        ListNode160 pB = headB;
        while (pA != pB){
            if (pA == null){
                pA = headB;
            }
            else {
                pA = pA.next;
            }
            if (pB == null){
                pB = headA;
            }
            else {
                pB = pB.next;
            }
        }
       return pA;
    }
}

public class P0160_IntersectionOfTwoLinkedLists {

    static ListNode160 buildList(int[] nums) {
        ListNode160 dummy = new ListNode160(0);
        ListNode160 current = dummy;

        for (int num : nums) {
            current.next = new ListNode160(num);
            current = current.next;
        }

        return dummy.next;
    }

    static ListNode160 getNodeAt(ListNode160 head, int index) {
        while (index-- > 0 && head != null) {
            head = head.next;
        }
        return head;
    }

    static ListNode160 buildPrefix(int[] nums, int length) {
        ListNode160 dummy = new ListNode160(0);
        ListNode160 current = dummy;

        for (int i = 0; i < length; i++) {
            current.next = new ListNode160(nums[i]);
            current = current.next;
        }

        return dummy.next;
    }

    static void printList(ListNode160 head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        int[] numsA = {4, 1, 8, 4, 5};
        int[] numsB = {5, 6, 1, 8, 4, 5};

        int skipA = 2;
        int skipB = 3;

        ListNode160 headA = buildList(numsA);
        ListNode160 headB = buildPrefix(numsB, skipB);

        ListNode160 intersection = getNodeAt(headA, skipA);

        ListNode160 current = headB;
        while (current.next != null) {
            current = current.next;
        }
        current.next = intersection;

        Solution160 solution = new Solution160();

        printList(headA);
        printList(headB);

        ListNode160 result = solution.getIntersectionNode(headA, headB);

        System.out.println(result == null ? "No intersection" : "Intersection at: " + result.val);
    }
}
