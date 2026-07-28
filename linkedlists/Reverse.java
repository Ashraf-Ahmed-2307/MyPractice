package com.java.linkedlists;

public class Reverse {
	
	public ListNode reversing(ListNode head) {
		
		
		if(head == null) {
			return null;
		}
		if(head.next == null) {
			return head;
		}
		
		ListNode currNode  = head;
		ListNode preNode = null;
		
		
		while(currNode !=null) {
			ListNode nextNode = currNode.next;
			currNode.next = preNode;
			preNode = currNode;
			currNode = nextNode;
			
		}
		
		head = preNode;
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
		
		System.out.println("Traverse Before Reverseing");
		Reverse rs = new Reverse();
		ListNode head = l1;
		System.out.println();
		rs.traverseList(head);
		
		
		System.out.println();
		System.out.println("Traverse After Reversing");
		head = rs.reversing(head);
		
		rs.traverseList(head);
		
	}
}
