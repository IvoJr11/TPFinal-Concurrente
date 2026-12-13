package Enlaces;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import Etapa2.Objects.Producto;
import Etapa3.Objects.Lote;

public class GestorLotes {
  private List<Producto> listaProductos = new ArrayList<>();
  private BlockingQueue<Lote> colaLotes = new LinkedBlockingQueue<>();
  private final int PROD_POR_LOTE;
  private final int CANT_ESTACIONES;
  private int envasadoresTrabajando;
  
  public GestorLotes(int p, int e, int c) {
    this.PROD_POR_LOTE = p;
    this.envasadoresTrabajando = e;
    this.CANT_ESTACIONES = c;
  }

  public synchronized void anadirEnvasado(Producto p) throws InterruptedException {
    listaProductos.add(p);
    if(listaProductos.size() == PROD_POR_LOTE) {
      crearLote();
    }
  }

  public Lote obtenerLote() throws InterruptedException {
    return colaLotes.take();
  }

  public void crearLote() {
    BlockingQueue<Producto> productosLote = new ArrayBlockingQueue<>(PROD_POR_LOTE, false, listaProductos);
    listaProductos.clear();
    
    Lote nuevoLote = new Lote(productosLote);
    colaLotes.add(nuevoLote);
    System.out.println("Lote creado correctamente! " + nuevoLote.toString());
  }

  public synchronized void finalizarJornada() throws InterruptedException {
    envasadoresTrabajando--;
    if (envasadoresTrabajando == 0) {
      if(!listaProductos.isEmpty()) {
        crearLote();
      }
      for(int i=0;i<CANT_ESTACIONES;i++) {
        colaLotes.put(new Lote(null, -1));
      }
    }
  }
}
