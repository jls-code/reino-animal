package es.iesjoseplanes.ed1dawdist.tarea4;

public class Perro extends Mamifero {

  public Perro( String nombre ) {
    super( nombre );
  }

    @Override
    public void dormir() {
        System.out.println("El perro debe dormir en función del ejercicio que realiza");
    }

    public void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    public void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    public void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.getNombre());
    }

    @Override
    public String toString() {
      return "Perro: " + this.getNombre();
    }

}
