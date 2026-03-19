package paqAnimales;

/**
 * Clase principal para ejecutar las pruebas del reino animal.
 * @author Tu Nombre
 */
public class Principal {

    public static void main(String[] args) {

        // Cambio de nombres de variables y uso de constructores con nombre
        Animal animal = new Animal("Ser Vivo Genérico");

        Mamifero mamifero = new Mamifero("Mamífero Base");

        Perro toby = new Perro("Toby");

        Gato isidoro = new Gato("Isidoro");
        isidoro.setPelos(4); // Uso del setter corregido

        animal = isidoro;

        Gato g;
        g = (Gato) animal;
        System.out.println("pelos de gato: " + g.getPelos());

        Animal array[] = new Animal[4];

        array[0] = animal;
        array[1] = mamifero;
        array[2] = toby;
        array[3] = isidoro;

        for (int i = 0; i < array.length; i++) {
            if (array[i] instanceof Perro) {
                System.out.println("El objeto " + i + " es un perro");

                Perro p = (Perro) array[i];
                p.ladrar();
            }

            if (array[i] instanceof Gato) {
                System.out.println("El objeto " + i + " es un gato");

                Gato anigato = (Gato) array[i];
                anigato.maullar();
            }
        }
    }
}