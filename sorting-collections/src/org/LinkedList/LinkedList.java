package org.LinkedList;

public class LinkedList {
	Node head = null;// head=current node
	public static int count = 0;

	void add(int ele) {
		count++;
		Node n = new Node(ele);
		if (head == null) {
			head = n;
		} else {
			Node temp = head;// temp is acting as a node obj
			while (temp.next != null) {
				temp = temp.next;
			}
			temp.next = n;
		}

	}

	void addFirst(int ele) {
		count++;
		Node n = new Node(ele);
		n.next = head;
		head = n;

	}

	public void display() {
		if (head == null) {
			System.out.println("LinkedList is empty");
		} else {
			Node temp = head;
			while (temp.next != null) {
				System.out.println(temp.data);
				temp = temp.next;
			}
			System.out.println(temp.data);
		}
	}

	void removeFirst() {
		count--;
		if (head == null) {
			System.out.println("LinkedList is empty");
		} else {
			System.out.println("--" + head.data + "--is succesfully deleted");
			head = head.next;

		}
	}

	// removes the first element in LL
	public void removeAt(int index) {// 4
		if (index < 0 && index > index) {
			System.out.println("linked list is empty");
		}

	}

	public void removeLast() {// 4
		if (head == null) {
			System.out.println("LinkedList is empty");
		} else if (head.next == null) {
			head = null;
		} else {
			Node temp = head;
			while (temp.next.next != null) {
				temp = temp.next;

			}
			temp.next = null;

		}

	}

}
