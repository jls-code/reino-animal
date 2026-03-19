package paqAnimales;

/**
 * Clase base que representa un Animal en el reino animal.
 * @author Tu Nombre
 */
public class Animal {

    private String nombre; // Encapsulado: visibilidad privada

    /**
     * Constructor de la clase Animal.
     * @param nombre El nombre del animal.
     */
    public Animal(String nombre) {
        this.nombre = nombre;
    }

    // Métodos Getter y Setter para el atributo encapsulado
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve la representación en cadena del animal.
     * @return El nombre del animal.
     */
    @Override
    public String toString() {
        return this.nombre;
    }

    void comer() {
        System.out.println("Necesita comer diariamente para sobrevivir");
    }

    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    void relacionar(Animal a) {
        // Acceso al nombre mediante el método getNombre()
        System.out.println("Con el animal: " + a.getNombre());
    }
}