package es.iesjoseplanes.ed1dawdist.tarea4;


/**
 * Representa un mamífero, que es un tipo de animal
 * con características propias como reproducción vivípara.
 */
public class Mamifero extends Animal {

  public Mamifero( String nombre ) {
    super( nombre );
  }

    @Override
    public void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    @Override
    public void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.getNombre());
    }

  /**
   * Devuelve una representación en texto del mamífero.
   *
   * @return nombre del mamífero
   */
  @Override
  public String toString() {
    return "Mamífero: " + this.getNombre();
  }
}
