class Guerrero extends Personaje {
   private int defensa;
   private  int fuerza;
    private  int nivel;
    





    public Guerrero( String nombre, int salud, int defensa, int fuerza, int nivel) {
        super(nombre, salud);
        this.defensa= defensa;
        this.fuerza= fuerza;
        this.nivel = nivel;

    }

      public void usarEspada() {
        System.out.println(nombre + " usa una espada.");
    }
public void GritoDesafio(){
    System.out.println(nombre + "Grita: parate de manos wachin");
}
public void GritoGuerra(){
    System.out.println(nombre + "Grita: Estoy en la guerra wachin");
}


}
