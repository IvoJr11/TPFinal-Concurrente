package Etapa2.Threads;

import java.util.concurrent.ThreadLocalRandom;

import Etapa2.GestorCinta;
import Etapa2.Objects.Producto;

public class Envasador implements Runnable {
  private GestorCinta gestor;

  public Envasador(GestorCinta g) {
    this.gestor = g;
  }

  public void run() {
    int random;
    boolean seguir = true;
    try {
      while(seguir) {
        Producto p = gestor.retirarProducto();
        System.out.println(Thread.currentThread().getName() + " retira " + p.getNombre() + " para envasado");
        random = ThreadLocalRandom.current().nextInt(500, 2000);
        System.out.println(Thread.currentThread().getName() + " retira " + p.getNombre() + " para envasado");
        Thread.sleep(random);
        p.setEsEnvasado(true);
        
        seguir = gestor.finalizarEnvasado();
        if(!seguir) {
          System.out.println("Se llegó al máximo de envasados");
        }
      }
    } catch (Exception e) {
      // TODO: handle exception
    }

  }
}
