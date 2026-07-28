import java.util.ArrayList;
import java.util.List;
public class Mago extends Personaje {

    private String elemento;
 private int mana;
 private   int inteligencia;
 List<String> hechizosConocidos;
private int nivel;
    public Mago(String nombre, int salud, int mana, int inteligencia, int nivel) {
        super(nombre, salud);
        this.mana = mana;
        this.inteligencia = inteligencia;
        hechizosConocidos = new ArrayList<>();
        this.nivel = nivel;
        this.elemento = elemento;
    }

    public void aprenderHechizo(String hechizo) {
        hechizosConocidos.add(hechizo);
        System.out.println(nombre +" aprendio "+ hechizo);
    }

    public void lanzarHechizo() {
        System.out.println(nombre + " lanza un hechizo.");
    }

    public void RecuperarMana(){
        System.out.println(nombre + "Recupera mana");
    }

    public void InvocacionDeElemento(){
         System.out.println(nombre + "Invoca su elemento de tipo" + elemento);
    }

 
}
