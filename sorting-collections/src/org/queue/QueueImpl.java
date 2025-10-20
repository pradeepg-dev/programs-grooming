package org.queue;

import java.util.Scanner;

public class QueueImpl {
	static int[] queue;
	static int front;
	static int rear;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.println("------------*------------");
			System.out.println("select a option : ");
			System.out
					.println("\n1.create Queue\n2.adding element\n3.for remove\n4.display()\n5.isFull()\n6.isEmpty()\n7.for exit");
			int n = sc.nextInt();
			switch (n) {
			case 1:
				System.out.println("enter the size for creating the queue");
				int size = sc.nextInt();
				createQueue(size);
				System.out.println("queue is created with the size of " + size);
				break;
			case 2:
				System.out.println("enter the elemenet for adding");
				int ele = sc.nextInt();
				add(ele);
				break;
			case 3:
				remove();
				System.out.println(queue[front] + " is succesully removed");
				break;
			case 4:
				display();
				break;
			case 5:
				System.out.println(isFull());
				break;
			case 6:
				System.out.println(isEmpty());
				break;
			case 7:
				System.out.println("Thank you");
				System.exit(0);
				break;
			default:
				System.out.println("you enterd wrong input");
			}
		}
	}

	public static boolean isEmpty() {
		if (rear == 0)
			return true;
		else
			return false;
	}

	public static boolean isFull() {
		if (rear == queue.length)
			return true;
		else
			return false;
	}

	public static void display() {
		if (isEmpty()) {
			System.out.println(" Queue is empty..");

		} else {
			System.out.println("Elements are : ");
			for (int i = front; i < rear; i++) {
				System.out.println(queue[i]);
			}
		}

	}

	public static void remove() {
		if (front == rear)
			System.out.println("queue is empty..");
		else
			// we should remove only front side
			// we have to shift entire array to one step forward
			// {10 20 30 40 50 0 0 0 0 0}
			for (int i = 0; i < rear - 1; i++) {
				queue[i] = queue[i + 1];
			}
		rear--;
		queue[rear] = 0;

	}

	public static void add(int ele) {

		if (rear == queue.length)
			System.out.println("queue is full");
		else {
			queue[rear] = ele;
			rear++;
		}

	}

	public static void createQueue(int n) {
		queue = new int[n];
		front = 0;
		rear = 0;

	}
}
