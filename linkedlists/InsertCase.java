package com.java.linkedlists;

public class InsertCase {
    public ListNode insertAtBeg(ListNode head, int valToInsert) {
        // create a new node
        ListNode newNode = new ListNode(valToInsert);

        // assigning New Node to head
        newNode.next = head;
        head = newNode;
        return head;
    }

    public ListNode insertAtpos(ListNode head, int valToInsert, int pos) {
        ListNode newNode = new ListNode(valToInsert);
        ListNode ptr = head;
        for (int i = 1; i < pos; i++) {
            ptr = ptr.next;
        }
        newNode.next = ptr.next;
        ptr.next = newNode;
        return head;
    }

    public void traverseList(ListNode head) {

        ListNode temp = head;
        while (temp != null) {
            System.out.println(temp.val + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {

        // creating list nodes
        ListNode l1 = new ListNode(5);
        ListNode l2 = new ListNode(6);
        ListNode l3 = new ListNode(15);

        // linking the nodes
        l1.next = l2;
        l2.next = l3;
        l3.next = null;

        ListNode head = l1;
        System.out.println("Before insertion travese list ");
        
        InsertCase ic = new InsertCase();
        ic.insertAtBeg(null, 0);
        System.out.println("After Inserting node at the beg");
        ic.traverseList(head);

    }
}
