public class ObjetoMagico {

    private String nombre;
  private  String tipo;
  private  int potencia;
 private   int durabilidad;

    public ObjetoMagico(String nombre, String tipo, int potencia, int durabilidad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.potencia = potencia;
        this.durabilidad = durabilidad;
    }

    public void UsarObjt(){
        System.out.println("El mago esta usando el Obejto magico"+ nombre);

    }

    public void Potenciaobjt(int potencia){
    System.out.println("la potencia del objeto es " + potencia);
    }

    public void RepararObj(int durabilidad){
        System.out.println("El mago esta reparando el Objeto magico");
        durabilidad = durabilidad + 10;
    }

}
