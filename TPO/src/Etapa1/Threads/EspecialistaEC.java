package Etapa1.Threads;

import java.util.concurrent.ThreadLocalRandom;

import Enlaces.GestorMateriales;
import Etapa1.SincronizadorEspecialistas;
import Etapa1.Objects.Bandeja;

public class EspecialistaEC extends EspecialistaThread {
  public EspecialistaEC(SincronizadorEspecialistas s, int c, GestorMateriales g) {
    super(s, c, g);
  }

  @Override
  public void realizarTarea(Bandeja b, int i) throws InterruptedException {
    int random;

		b.registrarResultadosEC("OK");
		random = ThreadLocalRandom.current().nextInt(1, 1000);
		Thread.sleep(random);
		System.out.println("----" + "ETAPA 1 |" + Thread.currentThread().getName() +  "| BANDEJA N°" + i + "----");
		System.out.println("Terminó de trabajar con la bandeja");
		System.out.println("Estado actual de bandeja: \n" + b.toString());

		b = sync.intercambiar(Thread.currentThread().getName(), b);
		random = ThreadLocalRandom.current().nextInt(1, 1000);
		Thread.sleep(random);
		b.registrarResultadosEC("OK");
		System.out.println("----" + "ETAPA 1 |" + Thread.currentThread().getName() +  "| BANDEJA N°" + i + "----");
    System.out.println("Estado actual de bandeja: \n" + b.toString());

		b = sync.intercambiar(Thread.currentThread().getName(), b);
		System.out.println("----" + "ETAPA 1 |" + Thread.currentThread().getName() +  "| BANDEJA N°" + i + "----");
		System.out.println("Volvió a su bandeja original");
  }
}
