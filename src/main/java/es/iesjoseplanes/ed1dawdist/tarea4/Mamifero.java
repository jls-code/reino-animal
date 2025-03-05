package es.iesjoseplanes.ed1dawdist.tarea4;

/**
 * Esta es la clase Mamifero que es una subclase de la superclase Animal,
 * los mamiferos son aquel grupo de animales que dan a luz a sus crías y las mamantan
 * con su propia leche
 * 
 * @author Steve
 */
public class Mamifero extends Animal {
    /**
     * Constructor que inicializa el nombre de un Mamifero
     * Este constructor llama al constructor de la superclase Animal
     * @param nombre es el nombre del mamifero
     */
    public Mamifero(String nombre) {
        super(nombre);
    }
    
    /**
     * Método que le perimte al Mamifero reproducirse
     * Método sobreescrito porque es heredado de la superclase Animal
     * Imprime un mensaje que indica que la reproducción del Mamifero es vivipara
     */    
    @Override
    void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }
    
    /**
     * Método que pormite al Mamifero relacionarse con otro animal
     * Método heredado de la clase Animal para relacionar un mamífero con otro animal
     * Imprime un mensaje que indica el nombre del mamifero con el que se relaciona
     * @param m es el Animal con el que se va a relacionar el Mamifero
     */
    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.getNombre());
    }
}
