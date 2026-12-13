package Etapa2.Threads;

import java.util.concurrent.ThreadLocalRandom;

import Enlaces.GestorMateriales;
import Etapa1.Objects.Bandeja;
import Etapa2.GestorCinta;
import Etapa2.Objects.Producto;

public class Operario implements Runnable {
  private int cantProductos;
  private GestorCinta gestorCinta;
  private GestorMateriales gestorMateriales;

  public Operario(int c, GestorCinta g, GestorMateriales gm) {
    this.cantProductos = c;
    this.gestorCinta = g;
    this.gestorMateriales = gm;
  }

  public void run() {
    try {
      int random;
      for(int i=1;i<=cantProductos;i++) {
        generarProducto(i);
        random = ThreadLocalRandom.current().nextInt(500, 2000);
        Thread.sleep(random);
      }
      System.out.println("----" + "ETAPA 2 |" + Thread.currentThread().getName() + "----");
      System.out.println("Finaliza su ejecución");
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(Thread.currentThread().getName() + " fue interrumpido.");
    }
  }
  
  public void generarProducto(int i) throws InterruptedException {
    Bandeja bandeja = gestorMateriales.tomarBandeja();
    Producto nuevoProducto = new Producto("(" + Thread.currentThread().getName() + " - P" + i + ")", bandeja.getPeso(), bandeja.getCaractCalidad());
    System.out.println("----" + "ETAPA 2 |" + Thread.currentThread().getName() + "----");
    System.out.println(nuevoProducto.getNombre() + " agregado a la cinta");
    gestorCinta.colocarProducto(nuevoProducto);
  }
}
