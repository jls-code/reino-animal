package es.educacionadistancia.ed1dawdist.tarea4;

/**
 * Clase que representa un mamífero.
 * Hereda de la clase Animal.
 * 
 * @author edwin
 */
public class Mamifero extends Animal {

    /**
     * Constructor sin parámetros de la clase Mamifero.
     */
    public Mamifero() {
    }

    /**
     * Constructor de la clase Mamifero que inicializa el nombre.
     * 
     * @param nombre nombre del mamífero
     */
    public Mamifero(String nombre) {
        super(nombre);
    }

    /**
     * Muestra un mensaje indicando el tipo de reproducción de los mamíferos.
     */
    @Override
    void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    /**
     * Muestra la relación del mamífero con otro animal.
     * 
     * @param m animal con el que se relaciona
     */
    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.getNombre());
    }
}