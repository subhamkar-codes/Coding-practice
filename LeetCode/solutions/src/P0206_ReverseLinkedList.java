import java.util.Scanner;

class ListNode206 {
    int val;
    ListNode206 next;

    ListNode206(int val) {
        this.val = val;
        this.next = null;
    }
}

class Solution206 {
    public ListNode206 reverseList(ListNode206 head) {
        ListNode206 prevNode = null;
        ListNode206 currNode = head;

        while (currNode != null){
            ListNode206 nextNode = currNode.next;
            currNode.next = prevNode;
            prevNode = currNode;

            currNode = nextNode;
        }


        return prevNode;
    }
}

public class P0206_ReverseLinkedList {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ListNode206 head = null;
        ListNode206 tail = null;

        for (int i = 0; i < n; i++) {
            ListNode206 node = new ListNode206(sc.nextInt());

            if (head == null) {
                head = node;
                tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
        }

        Solution206 solution = new Solution206();
        ListNode206 result = solution.reverseList(head);

        while (result != null) {
            System.out.print(result.val);

            if (result.next != null) {
                System.out.print(" -> ");
            }

            result = result.next;
        }

        System.out.println();
        sc.close();
    }
}