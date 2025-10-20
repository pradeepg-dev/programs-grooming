package Grooming;

public class Bike extends Vehicle {
	 static void ride() {
		System.out.println("Bike is riding");
	}

	public static void main(String[] args) {
		Bike v = new Bike();
//		Vehicle v = new Vehicle();
		v.ride();
	}
}


//method overload  :-
//1)--refernce
// 2) static
//3)complietime,


// methodoverride  
//1)--based object
//runtime
// non static