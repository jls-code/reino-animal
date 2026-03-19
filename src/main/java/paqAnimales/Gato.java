package paqAnimales;

/**
 * Representa a un Gato, descendiente de Mamífero.
 * @author Tu Nombre
 */
public class Gato extends Mamifero {

    private int pelos; // Encapsulado: visibilidad privada

    public Gato(String nombre) {
        super(nombre);
    }

    // Getter y Setter para pelos
    public int getPelos() {
        return pelos;
    }

    public void setPelos(int pelos) {
        this.pelos = pelos;
    }

    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.getNombre());
    }
}