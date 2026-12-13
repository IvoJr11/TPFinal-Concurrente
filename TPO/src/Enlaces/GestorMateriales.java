package Enlaces;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import Etapa1.Objects.Bandeja;

public class GestorMateriales {
  private BlockingQueue<Bandeja> listaDeBandejas = new LinkedBlockingQueue<>();

  public void agregarBandeja(Bandeja b) throws InterruptedException {
    listaDeBandejas.put(b);
  }

  public Bandeja tomarBandeja() throws InterruptedException {
    return listaDeBandejas.take();
  }
}
