package paqAnimales;

/**
 * Representa a los animales de tipo Mamífero.
 * @author Tu Nombre
 */
public class Mamifero extends Animal {

    public Mamifero(String nombre) {
        super(nombre);
    }

    @Override
    void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.getNombre());
    }
}