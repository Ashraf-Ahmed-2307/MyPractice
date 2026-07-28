package com.java.linkedlists;

public class TraverseLL {
    public void traverseList(ListNode head) {
        ListNode temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;

        }
    }

    public static void main(String[] args) {
        // creating list nodes
        ListNode l1 = new ListNode(2);
        ListNode l2 = new ListNode(5);
        ListNode l3 = new ListNode(8);

        l1.next = l2;
        l2.next = l3;
        l3.next = null;

        ListNode head = l1;
        TraverseLL t = new TraverseLL();
        t.traverseList(head);
    }
}
