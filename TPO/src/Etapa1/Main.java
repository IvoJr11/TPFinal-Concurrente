package Etapa1;

import Etapa1.Threads.EspecialistaEC;
import Etapa1.Threads.EspecialistaPP;

public class Main {
  public static void main(String[] args) {
    SincronizadorEspecialistas sync = new SincronizadorEspecialistas();
    int cantidadDeLotes = 10;
    Thread especialista1 = new Thread(new EspecialistaPP(sync, cantidadDeLotes), "HiloPP");
    Thread especialista2 = new Thread(new EspecialistaEC(sync, cantidadDeLotes), "HiloEC");
    especialista1.start();
    especialista2.start();
  }
}
