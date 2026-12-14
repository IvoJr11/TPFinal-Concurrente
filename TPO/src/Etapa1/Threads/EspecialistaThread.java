package Etapa1.Threads;

import java.util.concurrent.ThreadLocalRandom;

import Enlaces.GestorMateriales;
import Etapa1.SincronizadorEspecialistas;
import Etapa1.Objects.Bandeja;

public class EspecialistaThread implements Runnable {
	protected SincronizadorEspecialistas sync;
	private int cantLotes;
	private GestorMateriales gestorMateriales;

	public EspecialistaThread(SincronizadorEspecialistas s, int c, GestorMateriales g) {
		this.sync = s;
		this.cantLotes = c;
		this.gestorMateriales = g;
	}

	public void run() {
		int random;
		try {
			for(int i=1;i<=cantLotes;i++) {
				random = ThreadLocalRandom.current().nextInt(1,Bandeja.CANT_MAX_PORCIONES);
				Bandeja bandeja = new Bandeja("Bandeja " + i, random);
				realizarTarea(bandeja, i);
				gestorMateriales.agregarBandeja(bandeja);
				random = ThreadLocalRandom.current().nextInt(500, 3000);
				Thread.sleep(random);
			}
			System.out.println("----" + "ETAPA 1 | " + Thread.currentThread().getName() + "----");
			System.out.println("Termina su ciclo de vida");
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
      System.err.println(Thread.currentThread().getName() + " fue interrumpido.");
		}
	}

	protected void realizarTarea(Bandeja b, int i) throws InterruptedException {}
}
