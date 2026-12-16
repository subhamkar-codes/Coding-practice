import java.util.Scanner;

class Solution203 {
    public ListNode203 removeElements(ListNode203 head, int val) {

        ListNode203 prev = null;
        ListNode203 curr = head;

        while (curr != null){

            if (curr.val == val){
                if (curr == head){
                    head = curr.next;
                    curr = curr.next;
                }
                else {
                        prev.next = curr.next;
                        curr.next = prev.next;
                        curr = curr.next;
                }
            }
            else {
               prev = curr;
               curr = curr.next;

            }
        }
        return head;
    }
}

class ListNode203 {
    int val;
    ListNode203 next;

    ListNode203() {}

    ListNode203(int val) {
        this.val = val;
    }

    ListNode203(int val, ListNode203 next) {
        this.val = val;
        this.next = next;
    }
}

public class P0203_RemoveLinkedListElements {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ListNode203 head = null;
        ListNode203 tail = null;

        for (int i = 0; i < n; i++) {

            int value = sc.nextInt();
            ListNode203 newNode = new ListNode203(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        int val = sc.nextInt();

        Solution203 solution = new Solution203();
        head = solution.removeElements(head, val);

        ListNode203 current = head;

        while (current != null) {
            System.out.print(current.val + " ");
            current = current.next;
        }

        System.out.println();

        sc.close();
    }
}