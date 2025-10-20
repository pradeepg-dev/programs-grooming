package org.j;

import java.util.Stack;

public class Main2 {
	public static void main(String[] args) {
		GenericStack gs = new GenericStack();
		gs.push(36);
		System.out.println(gs.pop());
	}
}

class GenericStack<E> {
	Stack<E> stk = new Stack<>();

	public void push(E obj) {
		stk.push(obj);
	}

	public E pop() {
		E obj = stk.pop();
		return obj;
	}
}