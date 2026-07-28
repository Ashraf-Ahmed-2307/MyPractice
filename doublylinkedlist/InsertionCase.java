package com.java.doublylinkedlist;

public class InsertionCase {
	
	public void insertAtBeg(DoublyListNode node, int valToinsert ) {
		
		while(node.prev != null) {
			node = node.prev;
		}
		DoublyListNode newnode = new DoublyListNode(valToinsert);
		
		newnode.next = node;
		node.prev = newnode;
	}
	
	public void insertAtEnd(DoublyListNode node, int valToinsert) {
		while(node.next!=null) {
			node = node.next;
		}
		DoublyListNode newnode = new DoublyListNode(valToinsert);
		node.next = newnode;
		newnode.prev = node;
		
	}
	
	public void insertAtPos(DoublyListNode node, int valToinsert, int pos) {
		while(node.prev!=null) {
			node = node.prev;
		}
		DoublyListNode newnode = new DoublyListNode(valToinsert);
		for(int i=1; i<pos-1; i++) {
			node = node.next;
		}
		newnode.next = node.next;
		node.next.prev = newnode;
		node.next = newnode;
		newnode.prev = node;
		
		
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
		
		InsertionCase ic = new InsertionCase();
		ic.insertAtBeg(l2, 0);
		System.out.println("Insert At Beginning: ");
		ic.traverseAtBeg(l2);
		System.out.println();
		
		ic.insertAtEnd(l1, 7);
		System.out.println("Insert At End: ");
		ic.traverseAtBeg(l3);
		System.out.println();
		
		ic.insertAtPos(l3, 1, 2);
		System.out.println("Insert At pos: ");
		ic.traverseAtBeg(l3);
		
		
		
		
		
	}

}
