package Linked_List;

import java.util.ArrayList;
import java.util.List;

public class DetectCycle {
    public Node detectCycle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                slow = head;
                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }
                return slow; // cycle entry
            }
        }
        return null; // no cycle
    }

    public static void main(String[] args) {
        DetectCycle detectCycle = new DetectCycle();
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(2);
        head.printList(head);

    }
}
class Solution {
    public boolean isPalindrome(Node head) {
        List<Integer> arr = new ArrayList<>();
        for (Node curr = head; curr != null; curr = curr.next) {
            arr.add(curr.data);
        }
        int i = 0, j = arr.size() - 1;
        while (i < j) {
            if (!arr.get(i).equals(arr.get(j))) return false;
            i++;
            j--;
        }
        return true;
    }
    Solution solution = new Solution();
}