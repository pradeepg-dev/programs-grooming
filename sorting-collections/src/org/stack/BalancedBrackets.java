package org.stack;

public class BalancedBrackets {
	static char[] stack;
	static int top;
	static boolean flag = true;

	public static void push() {
		top++;
		stack[top] = '(';

	}

	public static void pop() {
		top--;
	}

	public static void main(String[] args) {
		String str = "()((()()))";
		stack = new char[str.length()];
		top = -1;
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch == '(')
				push();
			else if (ch == ')' && top == -1) {
				flag = false;
				break;
			} else if (ch == ')' && stack[top] == '(')
				pop();
		}
		if (top == -1 && flag == true)
			System.out.println("balanced");
		else
			System.out.println("un balanced");
	}

}
