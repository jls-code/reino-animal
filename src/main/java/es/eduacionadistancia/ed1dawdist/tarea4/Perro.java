package es.eduacionadistancia.ed1dawdist.tarea4;

/**
 * Clase que representa un perro.
 * Hereda de la clase Mamifero.
 *
 * @author TuNombre
 */
public class Perro extends Mamifero {

    /**
     * Constructor de la clase Perro.
     *
     * @param nombre Nombre del perro.
     */
    public Perro(String nombre) {
        super(nombre);
    }

    /**
     * Describe el comportamiento de descanso del perro.
     */
    @Override
    public void dormir() {
        System.out.println("El perro debe dormir en funcion del ejercicio que realiza");
    }

    /**
     * Simula el ladrido del perro.
     */
    public void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    /**
     * Simula el gruñido del perro.
     */
    public void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    /**
     * Relaciona un perro con otro animal.
     *
     * @param p Animal con el que se relaciona.
     */
    @Override
    public void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.getNombre());
    }
}