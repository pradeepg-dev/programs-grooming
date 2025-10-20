package org.gp;

class Main{
	public static void main(String[] args) {
	    int[] points_scored = {1, 1,3,6,2};
	    int no_of_students = 5;
	    int result = calculatePairs(points_scored, no_of_students);
	    System.out.println("Total count of pairs: " + result);
	}
	public static int calculatePairs(int[] points_scored, int no_of_students) {
	    int count = 0;
	    
	    for (int i = 0; i < no_of_students - 1; i++) {
	        for (int j = i + 1; j < no_of_students; j++) {
	            if (points_scored[i] > points_scored[j]) {
	                count++;
	            }
	        }
	    }
	    
	    return count;
	}

}
