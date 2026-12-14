package Etapa3.Threads;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.ThreadLocalRandom;

import Etapa3.EstacionSincronizada;

public class Tecnico implements Runnable {
  private EstacionSincronizada gestorEstacion;
  private EspecialidadTecnico role;

  public Tecnico(EstacionSincronizada e, EspecialidadTecnico es) {
    this.gestorEstacion = e;
    this.role = es;
  }

  public void run() {
    boolean finalizarJornada = false;
    int random;
    int i=1;
    while(!finalizarJornada) {
      try {
        preparacion(i);
        gestorEstacion.notificarPreparacion();
        random = ThreadLocalRandom.current().nextInt(500,2000);
        Thread.sleep(random);
        finalizarJornada = gestorEstacion.verificarFinJornada();
        if(!finalizarJornada) {
          System.out.println("----" + "ETAPA 3 | " + Thread.currentThread().getName() + "-" + role +  " | LOTE N°" + i + "----");
          System.out.println("Espera a realizar la inspección");
          gestorEstacion.notificarInspeccion();
          random = ThreadLocalRandom.current().nextInt(500,2000);
          Thread.sleep(random);
          System.out.println("----" + "ETAPA 3 | " + Thread.currentThread().getName() + "-" + role + " | LOTE N°" + i + "----");
          System.out.println("Espera a realizar la verificación");
          gestorEstacion.notificarVerificacion();
          random = ThreadLocalRandom.current().nextInt(500,2000);
          Thread.sleep(random);
          i++;
        } else {
          System.out.println("----" + "ETAPA 3 |" + Thread.currentThread().getName() + "-" + role + "| LOTE N°" + i + "----");
          System.out.println("Finaliza su ciclo de vida");
        }
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        System.err.println(Thread.currentThread().getName() + " fue interrumpido.");
      } catch (BrokenBarrierException e) {
        System.err.println(Thread.currentThread().getName() + " detiene su tarea: barrera rota.");
      }
    }
  }

  public void preparacion(int i) throws InterruptedException {
    System.out.println("----" + "ETAPA 3 | " + Thread.currentThread().getName() + "-" + role + " | LOTE N°" + i + "----");
    System.out.println("Está preparando sus instrumentos...");
    Thread.sleep(ThreadLocalRandom.current().nextInt(500,2000));
    System.out.println("----" + "ETAPA 3 | " + Thread.currentThread().getName() + "-" + role + " | LOTE N°" + i + "----");
    System.out.println("Terminó de prepararse");
  }
}
