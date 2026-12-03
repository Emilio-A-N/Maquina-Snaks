import java.util.List;
import java.util.ArrayList;


public class SnaksList {
    private static final List <Snack> inventario;

    /*public SnaksList(){
        this.inventario = new ArrayList<>();
    }*/

    //Al ser un atributo estatico no se tiene que crear con constructores de objetos.
    static{
        inventario = new ArrayList<>();
        inventario.add(new Snack("Patatas", 70));
        inventario.add(new Snack("Refresco", 50));
        inventario.add(new Snack("Bocata", 1.20));
    }
    public static void agregarSnack(Snack snackNuevo){
        inventario.add(snackNuevo);
        System.out.println(snackNuevo + " Agregado");
    }
    public static void mostrarSnacks(){
        System.out.println("--- Snacks en el inventario ---");
        inventario.forEach(unidad -> System.out.println(unidad.getIdSnack()+"-"+unidad.getNombre()+"-"+unidad.getPrecio()));
    }
    public static List<Snack>getSnaksList(){
        return inventario;
    }
}

