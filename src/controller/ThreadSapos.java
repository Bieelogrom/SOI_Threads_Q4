package controller;

import java.util.Random;

public class ThreadSapos extends Thread {
	
	private static int colocacao = 0;
	private String nomeDoSapo;
	
	public ThreadSapos(String nomeDoSapo) {
		this.nomeDoSapo = nomeDoSapo;
	}
	
	@Override
	public void run() {
		corrida();
	}

	private void corrida() {
		int tid = (int) threadId();
		Random rnd = new Random();
		System.out.print(tid+"Tr,Distância do sapo "+nomeDoSapo+": ");
		for(int i = 0; i < 100; i++) {
			System.out.print(i+" ");
			i += rnd.nextInt(10);
		}
		System.out.println();

        synchronized (ThreadSapos.class) { // garante ordem correta
            colocacao++;
            System.out.println(nomeDoSapo + " chegou! Colocação: " + colocacao + "º lugar");
        }
	}
}
