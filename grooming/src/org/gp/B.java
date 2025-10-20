package org.gp;

public class B {
public static void main(String[] args) {
	String input = "iantarcticarn";
	Object lastUnique = findLastUniqueCharacter(input);
	System.out.println(lastUnique); // This will print 'n'

}
public static Object findLastUniqueCharacter(String input) {
    int[] frequency = new int[26]; // Assuming only lowercase letters are considered

    // Count the frequency of each character in the string
    for (int i = 0; i < input.length(); i++) {
        char c = input.charAt(i);
        frequency[c - 'a']++;
    }

    // Iterate through the string in reverse order to find the last unique character
    for (int i = input.length() - 1; i >= 0; i--) {
        char c = input.charAt(i);
        if (frequency[c - 'a'] == 1) {
            return c;
        }
    }

    return "None"; // If no unique character is found, return 'n'
}

}
