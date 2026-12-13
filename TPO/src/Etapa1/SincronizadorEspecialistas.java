package Etapa1;

import java.util.concurrent.Exchanger;

import Etapa1.Objects.Bandeja;

public class SincronizadorEspecialistas {
  private Exchanger<Bandeja> exchanger = new Exchanger<>();

  public Bandeja intercambiar(String name, Bandeja bandeja) throws InterruptedException {
    System.out.println(name + " recibe la bandeja del otro hilo");
    return exchanger.exchange(bandeja);
  }
}
