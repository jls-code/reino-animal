package es.iesjoseplanes.ed1dawdist.tarea4;
/**
 * Clase Perro que es una sublcase de la clase Mamifero,
 * los perros son un tipo de mamifero que comparte caracteristicas básicas
 * con otros mamíferos, pertenece a la familia de los cánidos
 * 
 * @author Steve
 */
public class Perro extends Mamifero {
    /**
     * Constructor que inicializa el nombre de un Perro
     * Este constructor asigna un Nombre a un Perro, llamando al constructor de
     * la superclase Animal
     * 
     * @param nombre 
     */
    public Perro(String nombre) {
        super(nombre);
    }
    
    /**
     * Este es un método que hace al perro dormir
     * Es un método sobreescrito de la superclase Animal
     * Imprime un mensaje que indica que un duerme en función del ejercicio que realiza
     */
    @Override
    void dormir() {
        System.out.println("El perro debe dormir en funcion del ejericio que realiza");
    }

    /**
     * Este es un método que hace al perro ladrar
     * Es un método propio de la clase Perro
     * Imprime un mensaje que indica que ladrar es una labor social 
     */
    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    /**
     * Este es un método que hace al perro gruñir
     * Es un método propio de la clase Perro
     * Imprime un mensaje que indica que gruñir es un sonido ronco y sostenido
     */
    void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    /**
     * Este es un método que permite al perro relacionarse con otro Animal
     * Método sobreescrito porque es heredado de la clase Animal para relacionar un Perro con un Animal
     * Imprime un mensaje que indica el nombre del perro con el que se relaciona
     * 
     * @param p es el animal con el que se va a realcionar el Perro
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.getNombre());
    }
    
    /**
     * Método que imprime el nombre del Perro
     * Método sobreescrito por ser herdado de la superclase Animal
     * 
     * @return el nombre del Perro
     */
    @Override
    String ToString() {
        return super.ToString();
    }
}
