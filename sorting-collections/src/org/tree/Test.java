package org.tree;

public class Test {
	public static void main(String[] args) {

		BinaryTree b = new BinaryTree();
		Node root = new Node(50);
		System.out.println("BT is created with the " + root.data);
		int[] ar = { 50, 20, 8, 35, 90, 65, 98, 5, 12, 61, 75 };
		for (int i = 1; i < ar.length; i++)
			b.insert(root, ar[i]);
	}
	
	
}
