package Etapa3.Objects;

import java.util.StringJoiner;
import java.util.concurrent.BlockingQueue;

import Etapa2.Objects.Producto;

public class Lote {
  private BlockingQueue<Producto> listaProductos;
  private int fueInspeccionado = 0;

  public Lote(BlockingQueue<Producto> l) {
    this.listaProductos = l;
  }

  public Lote(BlockingQueue<Producto> l, int f) {
    this.listaProductos = l;
    this.fueInspeccionado = f;
  }

  public int getFueInspeccionado() {
    return this.fueInspeccionado;
  }

  public BlockingQueue<Producto> getListaProductos() {
    return listaProductos;
  }

  @Override
  public String toString() {
    if (listaProductos == null) {
      return "[Lote Fin de Jornada]";
    }

    StringJoiner joiner = new StringJoiner(", ", "[", "]");
    for (Producto p : listaProductos) {
      joiner.add(p.getNombre());
    }
    return joiner.toString();
  }
}
