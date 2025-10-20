package org.map;


public class HashMap {
	static int[] hashmap;

	static void createHashMap(int size) {
		hashmap = new int[size];
		for (int i = 0; i < hashmap.length; i++) {
			hashmap[i] = -1;
		}
		System.out.println("hashmap has been created with size " + size);

	}

	static void put(int ele) {
		int in = ele % hashmap.length;

		if (hashmap[in] != -1) {
			System.out.println("key is already occupaid");
		} else {
			hashmap[in] = ele;
			System.out.println(ele + " had been stored in hasmap with the key value: " + in);
		}

	}

	public static void main(String[] args) {
		createHashMap(10);
		put(10);
		put(21);
		put(55);
		put(32);
	}

}
