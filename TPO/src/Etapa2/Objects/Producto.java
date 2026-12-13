package Etapa2.Objects;

public class Producto {
  private boolean esEnvasado = false;
  private String nombre;
  private int peso;
  private String caractCalidad;

  public Producto(String n, int p, String c) {
    this.nombre = n;
    this.peso = p;
    this.caractCalidad = c;
  }

  public boolean getEsEnvasado() {
    return this.esEnvasado;
  }

  public void setEsEnvasado(boolean b) {
    this.esEnvasado = b;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public int getPeso() {
    return peso;
  }

  public void setPeso(int peso) {
    this.peso = peso;
  }

  public String getCaractCalidad() {
    return caractCalidad;
  }

  public void setCaractCalidad(String caractCalidad) {
    this.caractCalidad = caractCalidad;
  }

  public String toString() {
    return "\n-Está envasado: " + esEnvasado + "\n-Nombre: " + nombre + "\n-Peso: " + peso + "\n-Características de calidad: " + caractCalidad;
  }
}
