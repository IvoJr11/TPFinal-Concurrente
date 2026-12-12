package Etapa1.Threads;

import java.util.concurrent.ThreadLocalRandom;

import Etapa1.SincronizadorEspecialistas;
import Etapa1.Clases.Bandeja;

public class EspecialistaPP extends EspecialistaThread {
  public EspecialistaPP(SincronizadorEspecialistas s, int c) {
    super(s, c);
  }

  @Override
  public void realizarTarea(Bandeja b) throws InterruptedException {
    int random, peso;

		peso = ThreadLocalRandom.current().nextInt(1, 1500);
		b.registrarResultadosPP(peso);
		random = ThreadLocalRandom.current().nextInt(1, 1000);
		Thread.sleep(random);
		System.out.println(Thread.currentThread().getName() + " terminó de trabajar con la bandeja [" + b.getNombre() + "]");
		System.out.println("Estado actual de bandeja: \n" + b.toString());
    
		b = sync.intercambiar(Thread.currentThread().getName(), b);
		b.registrarResultadosPP(peso);
		random = ThreadLocalRandom.current().nextInt(1, 1000);
		Thread.sleep(random);
		System.out.println(Thread.currentThread().getName() + " terminó de trabajar con la bandeja [" + b.getNombre() + "]");
		System.out.println("Estado actual de bandeja: \n" + b.toString());
		
		b = sync.intercambiar(Thread.currentThread().getName(), b);
		System.out.println(Thread.currentThread().getName() + " volvió a su bandeja original");
  }
}
