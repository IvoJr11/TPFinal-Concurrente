package Etapa2.Threads;

import Etapa2.GestorCinta;
import Etapa2.Objects.Producto;

public class Operario implements Runnable {
  private int cantProductos;
  private GestorCinta gestor;

  public Operario(int c, GestorCinta g) {
    this.cantProductos = c;
    this.gestor = g;
  }

  public void run() {
    try {
      for(int i=1;i<=cantProductos;i++) {
        Producto p = new Producto("Producto " + i);
        gestor.colocarProducto(p);
        System.out.println(p.getNombre() + " agregado a la cinta");
        Thread.sleep(1000);
      }
      System.out.println(Thread.currentThread().getName() + " finaliza su ejecución");
    } catch (Exception e) {
      // TODO: handle exception
    }
  }
}
