
package Grooming;

public class Mobile {
	public int id;
	public String name;

	public  Mobile(int id, String name) {
		this.id = id;
		this.name = name;

	}

	public static void main(String[] args) {
		Mobile m = new Mobile(1, "Relame"); // runtime
		System.out.println(m.id);
		System.out.println(m.name);
	}
}
