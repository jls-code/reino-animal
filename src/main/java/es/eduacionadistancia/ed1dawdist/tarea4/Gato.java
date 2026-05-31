package es.eduacionadistancia.ed1dawdist.tarea4;

/**
 * Clase que representa un gato.
 * Hereda de la clase Mamifero.
 *
 * @author TuNombre
 */
public class Gato extends Mamifero {

    /**
     * Número de pelos del gato.
     */
    private int pelos;

    /**
     * Constructor de la clase Gato.
     *
     * @param nombre Nombre del gato.
     */
    public Gato(String nombre) {
        super(nombre);
    }

    /**
     * Obtiene el número de pelos.
     *
     * @return Número de pelos.
     */
    public int getPelos() {
        return pelos;
    }

    /**
     * Modifica el número de pelos.
     *
     * @param pelos Nuevo número de pelos.
     */
    public void setPelos(int pelos) {
        this.pelos = pelos;
    }

    /**
     * Describe el comportamiento de descanso del gato.
     */
    @Override
    public void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    /**
     * Simula el maullido de un gato.
     */
    public void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    /**
     * Relaciona un gato con otro animal.
     *
     * @param p Animal con el que se relaciona.
     */
    @Override
    public void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.getNombre());
    }
}