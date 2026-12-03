import java.io.Serializable;

public class Snack implements Serializable{
    private static int contadorSnacks;
    private int idSnack;
    private String nombre;
    private double precio;

    public Snack(){
        this.idSnack = ++ contadorSnacks; //si no funciona, poner ++Snack.contadorSnacks
    };

    public Snack (String nombre, double precio){
        this(); //Esto llama al constructor vacio y tiene que ir primero
        this.nombre = nombre;
        this.precio = precio;
    }
    public static int getContadorSnacks(){
        return contadorSnacks;
    }
    public int getIdSnack(){
        return this.idSnack;
    }
    public String getNombre(){
        return this.nombre;
    }
    public double getPrecio(){
        return this.precio;
    }
    public void setPrecio(String nombre){
        this.nombre = nombre;
    }
    public void setPrecio(double precioNuevo){
        if(precioNuevo < 0){
            throw new IllegalArgumentException ("No puede costar menos que 0");
        }
        this.precio = precioNuevo;
    }

}
