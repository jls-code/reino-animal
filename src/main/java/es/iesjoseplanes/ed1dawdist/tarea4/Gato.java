package es.iesjoseplanes.ed1dawdist.tarea4;

/**
 * Clase Gato que es una subclase de Mamifero,
 * los gatos son un tipo de mamifero que comparte caracteristicas básocas con otros mamiferos 
 * pero son diferentes, pertenece a la familia de los felinos
 * 
 * @author Steve
 */
public class Gato extends Mamifero {
    /**
     * Constructor que inicializa el nombre de un Gato
     * Asigna un nombre a un Gato, llamando al constructor de la clase Animal
     * 
     * @param nombre 
     */
    public Gato(String nombre) {
        super(nombre);
    }
    
    /**
     * Método que obtiene el número de pelos de un Gato
     * Método propio de la clase Gato
     * @return the pelos
     */
    public int getPelos() {
        return pelos;
    }

    /**
     * Método que establece la cantidad de pelos de un Gato
     * @param pelos the pelos to set
     */
    public void setPelos(int pelos) {
        this.pelos = pelos;
    }
    
    /**
     * @param pelos es el atributo que recibirá la cantidad de pelos de un Gato
     */
    private int pelos;

    /**
     * Método que permite al Gato dormir
     * Es un método sobreescrito porque se hereda de la superclase Animal
     * Imprime un mensaje que indica que el gato se pasa todo el día durmiendo
     */
    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    /**
     * Método que permite al gato maullar
     * Es un método propio de la clase Gato
     * Imprime un mensaje que indica que maullar es lo que hacen los gatos
     */
    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    /**
     * Método que permite al Gato relacionarse con otro Animal
     * Método sobreescrito porque es heredado de la clase Animal para relacionar un Gato con un Animal
     * @param p es el animal con el que se va a relacionar el Gato
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.getNombre());
    }

}
