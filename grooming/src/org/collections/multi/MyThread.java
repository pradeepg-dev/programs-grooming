package org.collections.multi;

class A {
	public synchronized void m1(B b) throws InterruptedException {
		System.out.println("calling B class last() ");
		Thread.sleep(1000);
		b.last();
	}

	public synchronized void last() {
		System.out.println("A class last() exicuted");
	}

}

class B {
	public synchronized void m2(A a) throws InterruptedException {
		System.out.println("calling A class last() ");
		Thread.sleep(1000);
		a.last();
	}

	public synchronized void last() {
		System.out.println("B class last() exicuted");
	}

}

public class MyThread extends Thread {
	Thread mt;
	A a = new A();
	B b = new B();

	public void method() throws InterruptedException {
		this.start();
		a.m1(b);
	}

	public void run() {
		try {
			b.m2(a);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static void main(String[] args) throws InterruptedException {
		MyThread t1 = new MyThread();
		t1.method();

	}
}
