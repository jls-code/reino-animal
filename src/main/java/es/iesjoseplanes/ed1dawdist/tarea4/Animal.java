package es.iesjoseplanes.ed1dawdist.tarea4;

/**
 * Clase base que representa un animal.
 * Contiene las propiedades y comportamientos comunes
 * a todos los animales del sistema.
 */
public class Animal {

    private String nombre;

   /**
   * Constructor que inicializa el nombre del animal.
   *
   * @param nombre nombre del animal
   */
    public Animal( String nombre ) {
      this.nombre = nombre;
    }

    public void comer() {
        System.out.println("Necesita comer diarimente para sobrevivir");
    }

    public void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    public void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    public void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }

   /**
   * Devuelve una representación en texto del animal.
   *
   * @return nombre del animal
   */
    @Override
    public String toString() {
      return this.getNombre();
    }

  /**
   * Devuelve el nombre del animal.
   *
   * @return nombre del animal
   */
  public String getNombre() {
    return nombre;
  }


  /**
   * Establece el nombre del animal.
   *
   * @param nombre nuevo nombre del animal
   */
  public void setNombre(String nombre) {
    this.nombre = nombre;
  }
}
