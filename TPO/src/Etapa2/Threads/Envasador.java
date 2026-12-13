package Etapa2.Threads;

import java.util.concurrent.ThreadLocalRandom;

import Enlaces.GestorLotes;
import Etapa2.GestorCinta;
import Etapa2.Objects.Producto;

public class Envasador implements Runnable {
  private GestorCinta gestorCinta;
  private GestorLotes gestorLotes;

  public Envasador(GestorCinta gc, GestorLotes gl) {
    this.gestorCinta = gc;
    this.gestorLotes = gl;
  }

  public void run() {
    int random;
    boolean seguir = true;
    int i = 1;
    try {
      while(seguir) {
        seguir = gestorCinta.intentarRetirar();
        if(seguir) {
          Producto p = gestorCinta.retirarProducto();
          System.out.println("----" + "ETAPA 2 |" + Thread.currentThread().getName() +  "| ENVASE N°" + i + "----");
          System.out.println("Retira " + p.getNombre() + " para envasado");
          random = ThreadLocalRandom.current().nextInt(500, 2000);
          Thread.sleep(random);
          p.setEsEnvasado(true);
          gestorLotes.anadirEnvasado(p);
          i++;
        }
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(Thread.currentThread().getName() + " fue interrumpido.");
    } finally {
      try {
        System.out.println("----" + "ETAPA 2 |" + Thread.currentThread().getName() +  "| ENVASE N°" + i + "----");
        System.out.println("Termina su ciclo de vida");
        gestorLotes.finalizarJornada();
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        System.err.println(Thread.currentThread().getName() + " fue interrumpido.");
      }
    }

  }
}
