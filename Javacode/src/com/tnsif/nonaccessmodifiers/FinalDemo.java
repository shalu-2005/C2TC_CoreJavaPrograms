package com.tnsif.nonaccessmodifiers;

final public class FinalDemo {
	
	
	final int x = 100;
	
	final void print() {
		System.out.println("Print the value of x: "+ x);
	}

	public static void main(String[] args) {
		
		FinalDemo fe = new FinalDemo();
		fe.print();
		fe.x = 200;
	
		
		fe.print();
		

	}

}

class Example extends FinalDemo{
	void print() {
		
	}
}
