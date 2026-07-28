package com.java.doublylinkedlist;

public class TraverseCase{
	
	public void traverseAtBeg(DoublyListNode node) {
		
		while(node.prev != null) {
			node = node.prev;
		}
		
		while(node != null) {
			System.out.print(node.val + " ");
			node = node.next;
		}
	}
	
	public void traverseAtEnd(DoublyListNode node) {
		while (node.next != null) {
			node = node.next;
		}
		
		while(node != null) {
			System.out.print(node.val + " ");
			node = node.prev;
		}
	}
	
	public static void main(String[] args) {
		DoublyListNode l1 = new DoublyListNode(2);
		DoublyListNode l2 = new DoublyListNode(9);
		DoublyListNode l3 = new DoublyListNode(3);
		DoublyListNode l4 = new DoublyListNode(6);
		
		l1.next = l2;
		l2.prev = l1;
		
		l2.next = l3;
		l3.prev = l2;
		
		l3.next = l4;
		l4.prev = l3;
		
		TraverseCase tc = new TraverseCase();
		System.out.println("Forward: ");
		tc.traverseAtBeg(l2);
		System.out.println();
		System.out.println("Backward: ");
		tc.traverseAtEnd(l2);
	}

}
