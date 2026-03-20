package es.educacionadistancia.ed1dawdist.tarea4;

/**
 * Clase que representa un animal del reino animal.
 * Contiene el nombre del animal y comportamientos generales.
 * 
 * @author edwin
 */
public class Animal {

    /**
     * Nombre del animal.
     */
    private String nombre;

    /**
     * Constructor sin parámetros de la clase Animal.
     */
    public Animal() {
    }

    /**
     * Constructor de la clase Animal que inicializa el nombre.
     * 
     * @param nombre nombre del animal
     */
    public Animal(String nombre) {
        this.nombre = nombre;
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
     * Modifica el nombre del animal.
     * 
     * @param nombre nuevo nombre del animal
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Muestra un mensaje indicando que el animal necesita comer.
     */
    void comer() {
        System.out.println("Necesita comer diarimente para sobrevivir");
    }

    /**
     * Muestra un mensaje indicando que dormir es necesario para descansar.
     */
    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    /**
     * Muestra un mensaje relacionado con la reproducción del animal.
     */
    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    /**
     * Muestra la relación del animal con otro animal.
     * 
     * @param a animal con el que se relaciona
     */
    void relacionar(Animal a) {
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
}