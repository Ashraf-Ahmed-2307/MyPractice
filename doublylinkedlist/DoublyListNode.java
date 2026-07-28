package com.java.doublylinkedlist;

public class DoublyListNode {
	int val ;
	DoublyListNode next;
	DoublyListNode prev;
	
	public DoublyListNode(int x) {
		this.val = x;
		next = null;
		prev = null;
	}
	
	public static void main(String[] args) {
		
		DoublyListNode l1 = new DoublyListNode(2);
		DoublyListNode l2 = new DoublyListNode(5);
		DoublyListNode l3 = new DoublyListNode(8);
		
		l1.next = l2;
		l2.prev = l1;
		l2.next = l3;
		l3.prev = l2;
		
		System.out.println("Forward Traversing: ");
		DoublyListNode tempf = l1;
		while(tempf!=null) {
			System.out.print(tempf.val+" ");
			tempf = tempf.next;	
		}
		
		System.out.println();
		
		System.out.println("Backward Traversing: ");
		DoublyListNode tempb = l3;
		while(tempb!=null) {
			System.out.print(tempb.val+" ");
			tempb = tempb.prev;
		}
		
	}

}
