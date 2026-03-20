package es.educacionadistancia.ed1dawdist.tarea4;

/**
 * Clase principal del programa.
 * Contiene el método main desde el que se crean y prueban
 * los objetos del proyecto reino animal.
 * 
 * @author edwin
 */
public class Principal {

    /**
     * Constructor privado para evitar la creación de objetos de esta clase.
     */
    private Principal() {
    }

    /**
     * Método principal del programa.
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {

        /*
        Esquema de clases de reino-animal        
                          Animal
                            |
                            |
                        Mamifero
                        /       \
                       /         \        
                  Perro          Gato
        */

        Animal animal = new Animal("Leon");
        Mamifero mamifero = new Mamifero("Ballena");
        Perro toby = new Perro("Toby");
        Gato isidoro = new Gato("Isidoro");

        isidoro.setPelos(4);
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