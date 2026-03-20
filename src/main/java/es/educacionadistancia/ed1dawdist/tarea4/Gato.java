package es.educacionadistancia.ed1dawdist.tarea4;

/**
 * Clase que representa un gato.
 * Hereda de la clase Mamifero.
 * 
 * @author edwin
 */
public class Gato extends Mamifero {

    /**
     * Cantidad de pelos del gato.
     */
    private int pelos;

    /**
     * Constructor sin parámetros de la clase Gato.
     */
    public Gato() {
    }

    /**
     * Constructor de la clase Gato que inicializa el nombre.
     * 
     * @param nombre nombre del gato
     */
    public Gato(String nombre) {
        super(nombre);
    }

    /**
     * Devuelve la cantidad de pelos del gato.
     * 
     * @return cantidad de pelos
     */
    public int getPelos() {
        return pelos;
    }

    /**
     * Modifica la cantidad de pelos del gato.
     * 
     * @param pelos nueva cantidad de pelos
     */
    public void setPelos(int pelos) {
        this.pelos = pelos;
    }

    /**
     * Muestra un mensaje sobre el descanso del gato.
     */
    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    /**
     * Muestra un mensaje relacionado con el maullido del gato.
     */
    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    /**
     * Muestra la relación del gato con otro animal.
     * 
     * @param p animal con el que se relaciona
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.getNombre());
    }
}