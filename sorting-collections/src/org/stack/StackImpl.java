package org.stack;

import java.util.Arrays;
import java.util.Scanner;
/*
 * -we are creating a stack by using array implementation**
 * Driven menu is vvimp
 * 
 */

public class StackImpl {
	static int index;
	static int[] stack;

	public static void createStack(int size) {
		stack = new int[size];
		index = -1;
System.out.println("stack is created with size "+size);
	}

	public static void push(int ele) {
		if (index == stack.length - 1)
			System.out.println("stack over flow..");
		else {
			index++;
			stack[index] = ele;
			System.out.println(ele + " had been added");

		}
	}

	public static void pop() {
		if (index == -1)
			System.out.println("stack under flow..");
		else {
			System.out.println(stack[index] + " had been deleted");
//			stack[index] = -1;no need this line
			index--;

		}
	}

	public static boolean isEmpty() {
		return index == -1;
	}

	public static boolean isFull() {
		return index == stack.length - 1;
	}

	public static void display() {
		if (isEmpty() == true) {
			System.out.println("stack is empty");
		} else {
			System.out.println("stack elements are:- ");
			for (int i = index; i >= 0; i--) {
				System.out.println(stack[i]);
			}
		}

	}

	public static void peek() {
		if (index == -1)
			System.out.println("stack under flow..");
		else {
			System.out.println(stack[index]);

		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		createStack(3);
		push(10);
		push(20);
		display();
		push(30);
		pop();
		display();
//		while (true) {
//			System.out.println("\n\n..Stack implementation..");
//			System.out.println(
//					"\n1.create stack\n2.push()\n3.pop()\n4.display()\n5.isEmpty()\n6.isFull()\n7.peek()\n8.exist");
//
//			int op = sc.nextInt();
//			switch (op) {
//			case 1:
//				System.out.println("enter the size for creating the stack");
//				int size = sc.nextInt();
//				createStack(size);
//				break;
//			case 2:
//				System.out.println("enter the element for pushing the elemenet");
//				int ele = sc.nextInt();
//				push(ele);
//				break;
//			case 3:
//				pop();
//				break;
//			case 4:
//				display();
//				break;
//			case 5:
//				System.out.println(isEmpty());
//				break;
//			case 6:
//				System.out.println(isFull());
//				break;
//			case 7:
//				peek();
//				break;
//			case 8:
//				// for exit break will not work,break is used to break the condition/break the
//				// loop
//				System.exit(1);
//				break;
//			default:
//				System.out.println("you enterd wrong option");
//
//			}
//
//		}

	}
}
