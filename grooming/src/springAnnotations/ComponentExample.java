package springAnnotations;

class Car {
	public void start() {
		System.out.println("car has been started");
	}

}



public class ComponentExample {
	public static void main(String[] args) {
		Car c = new Car();
		c.start();
	}
}


