package view;

import controller.ThreadSapos;

public class Main {
	public static void main(String[] args) {
		
		
		for(int i = 1; i <= 5; i++) {
			ThreadSapos ts = new ThreadSapos(String.valueOf(i));
			ts.start();
		}
	}
}
