package Etapa1.Objects;

public class Bandeja {
  private String nombre;
  private int cantPorciones;
  private int peso;
  private int proporcion;
  private String estado;
  private String caractCalidad;
  public static final int CANT_MAX_PORCIONES = 20;

  public Bandeja(String n, int c) {
    this.nombre = n;
    this.cantPorciones = c;
  }

  public int getCantPorciones() {
    return cantPorciones;
  }

  public void setCantPorciones(int cantPorciones) {
    this.cantPorciones = cantPorciones;
  }

  public int getPeso() {
    return peso;
  }

  public void setPeso(int peso) {
    this.peso = peso;
  }

  public int getProporcion() {
    return proporcion;
  }

  public void setProporcion(int proporcion) {
    this.proporcion = proporcion;
  }

  public String getEstado() {
    return estado;
  }

  public void setEstado(String estado) {
    this.estado = estado;
  }

  public String getCaractCalidad() {
    return caractCalidad;
  }

  public void setCaractCalidad(String caractCalidad) {
    this.caractCalidad = caractCalidad;
  }

  public void registrarResultadosPP(int peso) {
    this.peso = peso;
    this.proporcion = peso/cantPorciones;
  }

  public void registrarResultadosEC(String e) {
    this.estado = e;
    this.caractCalidad = e;
  }

  public String getNombre() {
    return this.nombre;
  }

  public String toString() {
    return "-Nombre: " + nombre + "\n-CantPorciones: " + cantPorciones + "\n-Peso: " + peso + "\n-Proporcion: " + proporcion
    + "\n-Estado: " + estado + "\n-Caracteristicas de calidad: " + caractCalidad;
  }
}
