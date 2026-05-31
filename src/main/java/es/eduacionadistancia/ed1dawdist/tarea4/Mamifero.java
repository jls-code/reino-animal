package es.eduacionadistancia.ed1dawdist.tarea4;

/**
 * Clase que representa a los mamíferos.
 * Hereda de la clase Animal.
 *
 * @author TuNombre
 */
public class Mamifero extends Animal {

    /**
     * Constructor de la clase Mamifero.
     *
     * @param nombre Nombre del mamífero.
     */
    public Mamifero(String nombre) {
        super(nombre);
    }

    /**
     * Indica el tipo de reproducción de los mamíferos.
     */
    @Override
    public void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    /**
     * Relaciona un mamífero con otro animal.
     *
     * @param m Animal con el que se relaciona.
     */
    @Override
    public void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.getNombre());
    }
}