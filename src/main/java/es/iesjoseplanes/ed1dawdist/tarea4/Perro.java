package es.iesjoseplanes.ed1dawdist.tarea4;

/**
 * Clase que representa un perro.
 * Hereda de Mamifero e incorpora comportamientos específicos
 * como ladrar o gruñir.
 */
public class Perro extends Mamifero {

  public Perro( String nombre ) {
    super( nombre );
  }

    @Override
    public void dormir() {
        System.out.println("El perro debe dormir en función del ejercicio que realiza");
    }

    public void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    public void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    public void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.getNombre());
    }


  /**
   * Devuelve una representación en texto del Perro.
   *
   * @return nombre del perro
   */
    @Override
    public String toString() {
      return "Perro: " + this.getNombre();
    }

}
