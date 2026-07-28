package com.java.linkedlists;

public class DeleteCase {
	
	public ListNode deleteAtBeg(ListNode head) {
		head = head.next;
		return head;
	}
	
	public ListNode deleteAtPos(ListNode head, int pos) {
		ListNode ptr = head;
		
		for(int i=1; i<pos-1; i++) {
			ptr = ptr.next;
		}
		
		ListNode nodeToBeDeleted = ptr.next;
		ptr.next = nodeToBeDeleted.next;
		return head;
	}
	
	public ListNode deleteAtEnd(ListNode head) {
		ListNode ptr = head;
		while(ptr.next.next != null) {
			ptr = ptr.next;
		}
		ptr.next = null;
		return head;
	}
	
	public void traverseList(ListNode head) {
		ListNode temp = head;
		while(temp != null) {
			System.out.print(temp.val + " ");
			temp = temp.next;
		}
	}
	
	public static void main(String[] args) {
		
		ListNode l1 = new ListNode(2);
		ListNode l2 = new ListNode(5);
		ListNode l3 = new ListNode(7);
		ListNode l4 = new ListNode(3);
		ListNode l5 = new ListNode(1);
		ListNode l6 = new ListNode(9);
		ListNode l7 = new ListNode(6);
		ListNode l8 = new ListNode(4);
		
		l1.next = l2;
		l2.next = l3;
		l3.next = l4;
		l4.next = l5;
		l5.next = l6;
		l6.next = l7;
		l7.next = l8;
		l8.next = null;
		
		ListNode head = l1;
		DeleteCase dc = new DeleteCase();
		dc.traverseList(head);
		
		System.out.println();
		head = dc.deleteAtBeg(head);
		System.out.println("Delete At Beginning: ");
		dc.traverseList(head);
		
		System.out.println();
		dc.deleteAtPos(head, 3);
		System.out.println("Delete At Pos: ");
		dc.traverseList(head);
		
		System.out.println();
		dc.deleteAtEnd(head);
		System.out.println("Delete At End: ");
		dc.traverseList(head);
	}

}
