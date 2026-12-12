package Etapa2.Objects;

public class Producto {
  private boolean esEnvasado = false;
  private String nombre;

  public Producto(String n) {
    this.nombre = n;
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
}
