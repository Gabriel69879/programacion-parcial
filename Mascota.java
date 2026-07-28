public class Mascota {

   private int lealtad;
    private String nombre;

    public Mascota(String nombre, int lealtad) {
        this.nombre = nombre;
        this.lealtad = lealtad;
    }

    public void acompanar() {
        System.out.println(nombre + " empieza a seguir al guerrero");
    }

    public void ganarLealtad() {
     lealtad += 10;
    }

    public void verLealtad() {
        System.out.println("La lealtad es: " + lealtad);
    }
}
