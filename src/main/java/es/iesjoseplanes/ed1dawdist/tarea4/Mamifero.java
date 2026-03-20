package es.iesjoseplanes.ed1dawdist.tarea4;

public class Mamifero extends Animal {

  public Mamifero( String nombre ) {
    super( nombre );
  }

    @Override
    public void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    @Override
    public void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.getNombre());
    }
}
