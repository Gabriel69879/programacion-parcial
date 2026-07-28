public class Inventario {

    int capacidad;
    String[] inv;

    public Inventario(int capacidad) {
        this.capacidad = capacidad;
        inv = new String[capacidad];
    }

    public void agrItem(int pos, String item) {
        inv[pos] = item;
    }

    public void mostrarInv() {
        for (String item : inv) {
            System.out.println(item);
        }
    }


}
