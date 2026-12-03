package com.demo;

public class Dhiraj implements Runnable{
	@Override
	public void run() {
//		System.out.println("Run called");
//		for(int i=0; i<=5;i++) {
//			System.out.println(i + " " + Thread.currentThread().getName());
//			try {
//				Thread.sleep(1000);
//			} catch (Exception e) {
//				// TODO: handle exception
//			}
//		}
		
		String str = "======= Welcome to bakery Cakery =======";
		char[] c = str.toCharArray();
		for(int i=0; i<c.length; i++){
			try {
				Thread.sleep(200);
			} catch (Exception e) {
				// TODO: handle exception
			}
			System.out.print(c[i]);
		}
		
	}
	
	public static void main(String[] args) {
		Dhiraj dhiraj = new Dhiraj();
		
		Thread t1 = new Thread(dhiraj);
		t1.start();
		
		Thread t2 = new Thread(dhiraj);
		t2.start();
	}
}
