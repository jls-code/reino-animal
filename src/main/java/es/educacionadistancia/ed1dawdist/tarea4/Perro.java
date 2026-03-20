package es.educacionadistancia.ed1dawdist.tarea4;

/**
 * Clase que representa un perro.
 * Hereda de la clase Mamifero.
 * 
 * @author edwin
 */
public class Perro extends Mamifero {

    /**
     * Constructor sin parámetros de la clase Perro.
     */
    public Perro() {
    }

    /**
     * Constructor de la clase Perro que inicializa el nombre.
     * 
     * @param nombre nombre del perro
     */
    public Perro(String nombre) {
        super(nombre);
    }

    /**
     * Muestra un mensaje sobre el descanso del perro.
     */
    @Override
    void dormir() {
        System.out.println("El perro debe dormir en funcion del ejericio que realiza");
    }

    /**
     * Muestra un mensaje relacionado con el ladrido del perro.
     */
    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    /**
     * Muestra un mensaje relacionado con el gruñido del perro.
     */
    void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    /**
     * Muestra la relación del perro con otro animal.
     * 
     * @param p animal con el que se relaciona
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.getNombre());
    }
}