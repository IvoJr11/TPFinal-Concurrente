package Etapa1.Threads;

import java.util.concurrent.ThreadLocalRandom;

import Etapa1.SincronizadorEspecialistas;
import Etapa1.Clases.Bandeja;

public class EspecialistaThread implements Runnable {
	protected SincronizadorEspecialistas sync;
	private int cantLotes;

	public EspecialistaThread(SincronizadorEspecialistas s, int c) {
		this.sync = s;
		this.cantLotes = c;
	}

	public void run() {
		int random;
		try {
			for(int i=1;i<=cantLotes;i++) {
				random = ThreadLocalRandom.current().nextInt(1,20);
				Bandeja bandejaActual = new Bandeja("Bandeja " + i, random);
				realizarTarea(bandejaActual);
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	protected void realizarTarea(Bandeja b) throws InterruptedException {}
}
