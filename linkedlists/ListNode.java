package com.java.linkedlists;

public class ListNode {
    int val;
    ListNode next;

    // constructor to insert directly to create new node
    public ListNode(int x) {
        this.val = x;
    }

    public static void main(String[] args) {
        // creating multiple nodes
        ListNode l1 = new ListNode(2);
        ListNode l2 = new ListNode(4);
        ListNode l3 = new ListNode(6);
        ListNode l4 = new ListNode(8);
        ListNode l5 = new ListNode(10);

        // linking the nodes
        l1.next = l2;
        l2.next = l3;
        l3.next = l4;
        l4.next = l5;
        l5.next = null;

        ListNode temp = l1;
        

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;


        }
    }
}
