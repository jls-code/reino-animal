package es.iesjoseplanes.ed1dawdist.tarea4;

/**
 * Clase que representa un gato.
 * Hereda de Mamifero y añade características propias
 * como el número de pelos.
 */
public class Gato extends Mamifero {

    private int pelos;

  public Gato( String nombre ) {
    super( nombre );
  }

    @Override
    public void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    public void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    @Override
    public void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.getNombre());
    }

  /**
   * Devuelve el el tipo de pelo del gato.
   *
   * @return pelos del gato
   */
  public int getPelos() {
    return pelos;
  }

  public void setPelos(int pelos) {
    this.pelos = pelos;
  }

  /**
   * Devuelve una representación en texto del Gato.
   *
   * @return nombre del gato
   */
  @Override
  public String toString() {
    return "Gato: " + this.getNombre();
  }

}
