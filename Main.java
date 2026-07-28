import java.util.*;

class Personaje {
    String nombre;
    int salud;

    public Personaje(String nombre, int salud) {
        this.nombre = nombre;
        this.salud = salud;
    }

    public void atacar() {
        System.out.println(nombre + " está atacando.");
        
    }
}


public class Main {
        static Guerrero a = null;
        static Mago b = null;
        static Mascota c = null;
        static Inventario d = null;
        static ObjetoMagico de = null;
        static String[] inv = null;

    public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    int op=0;
    String hechizo = "";
do{
     System.out.println("------menu de opciones-----");
      System.out.println("1-crear guerrero");
       System.out.println("2-crear mago");
        System.out.println("3-crear mascota para un guerrero");
         System.out.println("4-crear inventario para un mago");
          System.out.println("5-crear objeto magico para un mago");
           System.out.println("6-utilizar mago");
           System.out.println("7-utilizar guerrero");
          System.out.println("8-salir");
    System.out.println("que opcion eliges:");
          op=sc.nextInt();
    switch (op){
        case 1:
   System.out.println("la salud es:");
    int salud= sc.nextInt();
    sc.nextLine();
    System.out.println("el nombre del guerrero es:");
    String nombre= sc.nextLine();
    System.out.println("cuanta defensa posee el guerrero:");
    int defensa=sc.nextInt();
    System.out.println("cuanta fuerza posee el guerrero");
    int fuerza= sc.nextInt();
    System.out.println("Cual es el nivel de su guerrero");
    int nivel= sc.nextInt();
    
   a= new Guerrero(nombre, salud, fuerza, defensa, nivel);
    System.out.println("el guerrero"+ nombre+"a sido creado");
    break;
    case 2:
    System.out.println("la salud es:");
    int saludm= sc.nextInt();
    sc.nextLine();
    System.out.println("el nombre del mago es:");
    String nombrem= sc.nextLine();
    System.out.println("el mana del mago es:");
    int mana= sc.nextInt();
    System.out.println("la inteligencia del mago es:");
    int inteligencia=sc.nextInt();
    sc.nextLine();
    System.out.println("que nivel es el mago");
    int nivelm= sc.nextInt();
    b= new Mago(nombrem, saludm, mana, inteligencia, nivelm);    
    System.out.println("Ingrese un hechizo inicial:");
    hechizo = sc.nextLine();
     System.out.println("Ingrese el elemento del mago");
     String elemento = sc.nextLine();
    System.out.println("el mago"+ nombrem +" a sido creado");

    b.aprenderHechizo(hechizo);

    break;
    case 3:
        System.out.println("como se llama la mascota");
        String nombremascota=sc.nextLine();
        sc.nextLine();
        System.out.println("cual es la lealtad inicial de la mascota");
        int lealtad=sc.nextInt();
       c=new Mascota(nombremascota, lealtad);
       break;
   case 4:
    System.out.println("que capacidad va a tener el inventario");
    int capacidad = sc.nextInt();

    inv = new String[capacidad];

    d = new Inventario(capacidad);
    break;
     case 5:
    
     System.out.println("nombre del objeto");
        String nombreobj=sc.nextLine();
        sc.nextLine();
        System.out.println("de que tipo es:");
        String tipo=sc.nextLine();
        System.out.println("cual es su potencia");
        int potencia=sc.nextInt();
        int durabilidad=0;
        System.out.println("cual es la durabilidad del obejeto");
        durabilidad=sc.nextInt();
        de=new ObjetoMagico(nombreobj, tipo, potencia, durabilidad);
        break;
        case 6:
            System.out.println("---mago---");
            System.out.println("9-aventar hechizo");
            System.out.println("10-aprender hechizo");
            System.out.println("11-usar objeto magico");
            System.out.println("12-reparar objeto");
            System.out.println("14-agregar item al inventario");
            System.out.println("16- ver inventario");
            System.out.println("----------");
            System.out.println("que opcin eliges");
            int opc= sc.nextInt();
            sc.nextLine();
            switch(opc){
                case 9:
                    b.lanzarHechizo();
                    break;
                case 10:
                    System.out.println("que hechizo quieres aprender");
                    hechizo=sc.nextLine();
                    b.aprenderHechizo(hechizo);
                    break;
                case 11:
                    de.UsarObjt();
                    break;
                case 12:
                    System.out.println("ingrese la nueva durabilidad");
                    int durabilidadd=sc.nextInt();
                    de.RepararObj(durabilidadd);
                    break;
                case 14:
                System.out.println("Ingrese el item a agregar al inventario:");
                String item = sc.nextLine();
                System.out.println("enquepocision desea agregar el item");
                int pos=sc.nextInt();
                inv[pos]=item;
                break;
                case 16:
                if(inv == null){
                System.out.println("Primero debe crear un inventario.");
                }else{
                for(int i = 0; i < inv.length; i++){
                 System.out.println(inv[i]);
               }
    }
    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
            break;
        case 7:
            System.out.println("Guerrero");
            System.out.println("17- Grito de Guerra");
            System.out.println("18- Grito de Desafio");
            System.out.println("19- usar espada");
            System.out.println("20- mascota seguir al guerrero");
            System.out.println("21- ver lealtad de la mascota");

            System.out.println("que opcion eliges");
            int opz= sc.nextInt();
            switch(opz){
                case 17:
                    a.GritoGuerra();
                    break;
                case 18:
                    a.GritoDesafio();
                    break;
                case 19:
                    a.usarEspada();
                    break;
                case 20:
                    c.acompanar();
                    break;
                case 21:
                    c.verLealtad();
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
            break;
        case 8:
            System.out.println("Saliendo...");
            break;
        default:
            System.out.println("Opcion invalida");
            break;

    }
    }while(op!=8);  
}
}
