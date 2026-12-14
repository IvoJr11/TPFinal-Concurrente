import Enlaces.GestorLotes;
import Enlaces.GestorMateriales;
import Etapa1.SincronizadorEspecialistas;
import Etapa1.Threads.EspecialistaEC;
import Etapa1.Threads.EspecialistaPP;
import Etapa2.GestorCinta;
import Etapa2.Threads.Envasador;
import Etapa2.Threads.Operario;
import Etapa3.EstacionSincronizada;
import Etapa3.Threads.EspecialidadTecnico;
import Etapa3.Threads.Tecnico;

public class App {
	public static void main(String[] args) throws Exception {
		final int cantLotesEtapa1 = 10;
    final int cantOperarios = 10;
		final int prodPorOperario = (cantLotesEtapa1*2)/cantOperarios;
		final int cantEnvasadores = 10;
		final int tecnicosPorEstacion = 10;
		final int cantEstaciones = 5;
		final int tamLote = 12;
		if (cantLotesEtapa1 <=0 || cantOperarios <= 0 || cantEnvasadores <= 0 || cantEstaciones <= 0 || tamLote <= 0) {
			throw new IllegalArgumentException("Los parámetros deben ser mayores que 1");
		}
		if (tecnicosPorEstacion <= 3) {
			throw new IllegalArgumentException("Los tecnicos por estación deben ser como mínimo 4");
		}
		GestorLotes gestorLotes = new GestorLotes(tamLote, tecnicosPorEstacion, cantEstaciones);
		GestorMateriales gestorMateriales = new GestorMateriales();
		if (gestorLotes.equals(null) || gestorMateriales.equals(null)) {
			throw new IllegalArgumentException("Los gestores no deben ser nulos");
		}
		primeraEtapa(cantLotesEtapa1, gestorMateriales);
		segundaEtapa(gestorLotes, gestorMateriales, cantEnvasadores, cantOperarios, prodPorOperario);
		terceraEtapa(gestorLotes, tecnicosPorEstacion, cantEstaciones);
	}

	public static void primeraEtapa(int cantidadDeLotes, GestorMateriales gestorMateriales) {
		SincronizadorEspecialistas sync = new SincronizadorEspecialistas();
		Thread especialista1 = new Thread(new EspecialistaPP(sync, cantidadDeLotes, gestorMateriales), "HiloPP");
		Thread especialista2 = new Thread(new EspecialistaEC(sync, cantidadDeLotes, gestorMateriales), "HiloEC");
		especialista1.start();
		especialista2.start();
	}
    
	public static void segundaEtapa(GestorLotes gestorLotes, GestorMateriales gestorMateriales, int cantEnvasadores, int cantOperarios, int prodPorOperario) {
		int capacidadCinta = 15;
    Thread[] envasadores = new Thread[cantEnvasadores];
    Thread[] operarios = new Thread[cantOperarios];
    GestorCinta gestor = new GestorCinta(capacidadCinta, cantOperarios*prodPorOperario);
    for(int i=0;i<cantEnvasadores;i++) {
      envasadores[i] = new Thread(new Envasador(gestor, gestorLotes), "Envasador " + i);
    }
    for(int i=0;i<cantOperarios;i++) {
      operarios[i] = new Thread(new Operario(prodPorOperario, gestor, gestorMateriales), "Operario " + i);
    }
    for(Thread thread : envasadores) {
      thread.start();
    }
    for(Thread thread : operarios) {
      thread.start();
    }
	}

	public static void terceraEtapa(GestorLotes g, int t, int m) {
		int totalTecnicos = t*m;
		Thread[] listaTecnicos = new Thread[totalTecnicos];
		EstacionSincronizada[] listaEstaciones = new EstacionSincronizada[m];
		int k=0;
		int resto;
		for(int i=0;i<m;i++) {
			listaEstaciones[i] = new EstacionSincronizada(t, g);
			for(int j=1;j<=t;j++) {
				resto = j%4; 
				switch (resto) {
					case 1:
						listaTecnicos[k] = new Thread(new Tecnico(listaEstaciones[i], EspecialidadTecnico.VERF_PESO), "(E" + i + "-T" + j + ")");
						break;
					case 2:
						listaTecnicos[k] = new Thread(new Tecnico(listaEstaciones[i], EspecialidadTecnico.VERF_ETIQUETADO), "(E" + i + "-T" + j + ")");
						break;
					case 3:
						listaTecnicos[k] = new Thread(new Tecnico(listaEstaciones[i], EspecialidadTecnico.VERF_SELLADO), "(E" + i + "-T" + j + ")");
						break;
					case 0:
						listaTecnicos[k] = new Thread(new Tecnico(listaEstaciones[i], EspecialidadTecnico.VER_ASPECTO), "(E" + i + "-T" + j + ")");
						break;
				}
				k++;
			}
		}
		for (Thread tecnico : listaTecnicos) {
			tecnico.start();
		}
	}
}
