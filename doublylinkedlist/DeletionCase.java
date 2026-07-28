package com.java.doublylinkedlist;

public class DeletionCase {
	
	public void deleteAtBeg(DoublyListNode node) {
		while(node.prev != null) {
			node = node.prev;
		}
		node.next.prev = null;
		node.next = null;
		
	}
	
	public void deleteAtEnd(DoublyListNode node) {
		while(node.next != null) {
			node = node.next;
		}
		
		node.prev.next = null;
	}
	public void traverseAtBeg(DoublyListNode node) {
		
		while(node.prev != null) {
			node = node.prev;
		}
		
		while(node != null) {
			System.out.print(node.val + " ");
			node = node.next;
		}
	}
	
	public void deleteAtPos(DoublyListNode node, int pos) {
		while(node.prev != null) {
			node = node.prev;
		}
		
		for(int i=1; i<pos-1; i++) {
			node = node.next;
		}
		node.next = node.next.next;
		node.next.next.prev = node;
	}
	
	
	public static void main(String[] args) {
		DoublyListNode l1 = new DoublyListNode(2);
		DoublyListNode l2 = new DoublyListNode(9);
		DoublyListNode l3 = new DoublyListNode(3);
		DoublyListNode l4 = new DoublyListNode(6);
		DoublyListNode l5 = new DoublyListNode(7);
		
		
		l1.next = l2;
		l2.prev = l1;
		
		l2.next = l3;
		l3.prev = l2;
		
		l3.next = l4;
		l4.prev = l3;
		
		l4.next = l5;
		l5.prev = l4;
		
		DeletionCase dc = new DeletionCase();
		System.out.println("Traversal : ");
		dc.traverseAtBeg(l3);
		System.out.println();
		/*
		dc.deleteAtBeg(l4);
		System.out.println("Delete At Beg: ");
		dc.traverseAtBeg(l4);
		System.out.println();
		
		dc.deleteAtEnd(l3);
		System.out.println("Delete at end: ");
		dc.traverseAtBeg(l2);*/
		System.out.println();
		
		dc.deleteAtPos(l2, 2);
		System.out.println("Delete At pos: ");
		dc.traverseAtBeg(l2);
		
		
		
	}

}
