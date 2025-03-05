package es.iesjoseplanes.ed1dawdist.tarea4;
/**
 * <h2> Esto es un ejemplo de documentación </h2>
 * Puedo añadir etiquetas HTML, para <b>mejorar</b> la presentación
 * Por ejemplo añadiendo viñetas
 * <ul>
 *  <li> Inserción de registros</li>
 *  <li> Borrado y modificación de los resgistros</li>
 * </ul>
 * Esta es una clase que representa a un Animal e incluye algunos comportamientos básicos
 * 
 * @author Steve
 * @version 1.0
 */
public class Animal {
    /**
     * @param nombre es el atributo que recibirá el nombre del animal
     */
    private String nombre;
    
    /**
     * Método que obtiene el nombre del animal
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Método que establece el nombre del animal
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    /**
     * Este es el constructor que incializa el nombre de un animal
     * @param nombre es el nombre del animal
     */
    public Animal(String nombre) {
        this.nombre = nombre;
    }
    
    /**
     * Método que hace al animal comer
     * Imprime un mensaje que indica que el animal necesita comer
     */
    void comer() {
        System.out.println("Necesita comer diarimente para sobrevivir");
    }
    
    /**
     * Método que hace al animal dormir
     * Imprime un mensaje que indica que el animal necesita dormir
     */
    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    /**
     * Método que hace al animal reproducir
     * Imprime un mensaje que indica que el animal debe reproducirse
     */
    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    /**
     * Método que hace al animal relacionarse con otro animal
     * @param a es el animal con el que se relaciona
     */
    void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }
    
    /**
     * Método que imprime el nombre del animal
     * @return el nombre del Animal
     */
    String ToString() {
        return this.getNombre();
    }
    
}
