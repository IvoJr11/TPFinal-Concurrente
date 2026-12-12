package Etapa2;

import Etapa2.Threads.Envasador;
import Etapa2.Threads.Operario;

public class Main {
  public static void main(String[] args) {
    int capacidadCinta = 15;
    int prodPorOperario = 10;
    int x = 10;
    int z = 12;
    Thread[] envasadores = new Thread[x];
    Thread[] operarios = new Thread[z];
    GestorCinta gestor = new GestorCinta(capacidadCinta, x*prodPorOperario);
    for(int i=0;i<x;i++) {
      envasadores[i] = new Thread(new Envasador(gestor), "Envasador " + i);
    }
    for(int i=0;i<z;i++) {
      operarios[i] = new Thread(new Operario(prodPorOperario, gestor), "Operario " + i);
    }
    for(Thread thread : envasadores) {
      thread.start();
    }
    for(Thread thread : operarios) {
      thread.start();
    }
  }
}
