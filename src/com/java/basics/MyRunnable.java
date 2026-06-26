package com.java.basics;

public class MyRunnable {
	/*@Override
	public void run() {
		for(int i=0; i<=10; i++) {
			System.out.println("Seetha thread");
		}
	}*/
	public static void main(String[] args) {
		Runnable r = ()->{
			for(int i=0; i<=10; i++) {
				System.out.println("Seetha thread....");
			}
		};
		
		// MyRunnable mr = new MyRunnable();
		
		Thread t = new Thread(r);
		t.start();
		
	}
}

