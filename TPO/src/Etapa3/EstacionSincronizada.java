package Etapa3;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

import Enlaces.GestorLotes;
import Etapa3.Objects.Lote;

public class EstacionSincronizada {
  private CyclicBarrier barreraPreparacion;
  private CyclicBarrier barreraInspeccion;
  private CyclicBarrier barreraAnalisis;
  private GestorLotes gestorLotes;
  private Lote lote;
  private boolean finalizarJornada = false;

  public EstacionSincronizada(int t, GestorLotes g) {
    this.barreraPreparacion = new CyclicBarrier(t, () -> {
      try {
        lote = gestorLotes.obtenerLote();
        if(lote.getFueInspeccionado() == -1) {
          finalizarJornada = true;
        }
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
    });
    this.barreraInspeccion = new CyclicBarrier(t, () -> {
      System.out.println("Se inicia la etapa de inspección conjunta");
    });
    this.barreraAnalisis = new CyclicBarrier(t);
    this.gestorLotes = g;
  }

  public void notificarPreparacion() throws BrokenBarrierException, InterruptedException {
    barreraPreparacion.await();
  }

  public synchronized boolean verificarFinJornada() {    
    return finalizarJornada;
  }

  public void notificarInspeccion() throws BrokenBarrierException, InterruptedException {
    barreraInspeccion.await();
  }

  public void notificarVerificacion() throws BrokenBarrierException, InterruptedException {
    barreraAnalisis.await();
  }

}
