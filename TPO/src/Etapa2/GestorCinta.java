package Etapa2;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

import Etapa2.Objects.Producto;

public class GestorCinta {
  private ArrayBlockingQueue<Producto> cintaProductos;
  private final int envasadosMaximos;
  AtomicInteger productosEnvasados = new AtomicInteger(0);

  public GestorCinta(int prodMaximos, int m) {
    this.cintaProductos = new ArrayBlockingQueue<>(prodMaximos);
    this.envasadosMaximos = m;
  }

  public void colocarProducto(Producto p) throws InterruptedException {
    cintaProductos.put(p);
  }
  
  public boolean intentarRetirar() {
    int miValor = productosEnvasados.addAndGet(1);
    boolean puedeRetirar = miValor <= envasadosMaximos;
    if(puedeRetirar) {
      System.out.println("Cantidad de envasados: " + miValor);
    }
    return puedeRetirar;
  }
  
  public Producto retirarProducto() throws InterruptedException {
    return cintaProductos.take();
  }

}
