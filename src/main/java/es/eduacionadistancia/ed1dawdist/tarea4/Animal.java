package es.eduacionadistancia.ed1dawdist.tarea4;

/**
 * Clase base que representa un animal del reino animal.
 * Define las características y comportamientos comunes.
 *
 * @author TuNombre
 */
public class Animal {

    /**
     * Nombre del animal.
     */
    private String nombre;

    /**
     * Constructor de la clase Animal.
     *
     * @param nombre Nombre del animal.
     */
    public Animal(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Simula la alimentación del animal.
     */
    public void comer() {
        System.out.println("Necesita comer diariamente para sobrevivir");
    }

    /**
     * Simula el descanso del animal.
     */
    public void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    /**
     * Simula la reproducción del animal.
     */
    public void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    /**
     * Relaciona un animal con otro.
     *
     * @param a Animal con el que se relaciona.
     */
    public void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }

    /**
     * Obtiene el nombre del animal.
     *
     * @return Nombre del animal.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Modifica el nombre del animal.
     *
     * @param nombre Nuevo nombre del animal.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve la información del animal.
     *
     * @return Cadena con la información del animal.
     */
    @Override
    public String toString() {
        return "Animal{nombre=" + nombre + "}";
    }
}