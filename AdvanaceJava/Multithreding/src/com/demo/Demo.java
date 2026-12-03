package com.demo;

import java.util.Iterator;

public class Demo extends Thread{
	
	@Override
	public void run() {
		System.out.println("run method called: " + Thread.currentThread().getName());
		for(int i=0; i<=5;i++) {
			System.out.println(i + " " + Thread.currentThread().getName());
		}
	}
	
	public static void main(String[] args) {
		Demo d1 = new Demo();
		d1.setName("Dhiraj1");
//		System.out.println(d1.getName());
		d1.start();
		
		Demo d2 = new Demo();
		d2.setName("Dhiraj2");
//		System.out.println(d2.getName());
		d2.start();
		
//		Demo d3 = new Demo();
//		d3.setName("Dhiraj3");
////		System.out.println(d3.getName());
//		d3.start();
//		
//		Demo d4 = new Demo();
//		d4.setName("Dhiraj4");
////		System.out.println(d4.getName());
//		d4.start();
	}
}
