package org.LinkedList;

public class TestLinkedList {
	public static void main(String[] args) {
		LinkedList l = new LinkedList();
		l.add(10);
		l.add(20);
		
		l.display();
		l.removeLast();
		l.display();

	}
}
