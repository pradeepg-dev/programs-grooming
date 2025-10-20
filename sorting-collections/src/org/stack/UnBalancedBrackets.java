package org.stack;

public class UnBalancedBrackets {
	static char[] stack;
	static int index;
	static boolean flag = true;

	public static void push(char c) {
		index++;
		stack[index] = c;
	}

	public static void pop() {
		index--;
	}

	public static void main(String[] args) {
		String str = "({[]})";
		stack = new char[str.length()];
		index = -1;
		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);
			if (c == '(' || c == '{' || c == '[') {
				push(c);
			}

			else if (index != -1 && ((c == '}' && stack[index] == '{') || (c == ']' && stack[index] == '[')
					|| (c == ')' && stack[index] == '('))) {
				pop();
			} else {
				flag = false;
				break;
			}

		}

		if (index == -1 && flag == true) {
			System.out.println("Balanced brackets");
		} else {
			System.out.println("Un Balanced brackets");
		}
	}

}
