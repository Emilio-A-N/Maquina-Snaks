import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

        public static void main(String[] args) {
            maquinaSnack();
        }
    
        public static void maquinaSnack(){
            boolean salir = false;
            Scanner consola = new Scanner(System.in);
            List<Snack>productos = new ArrayList<>();
            System.out.println("*** Maquina de Snacks ***");
            SnaksList.mostrarSnacks();

            while(!salir){
                try{
                    var opcion  = mostrarMenu(consola);
                    salir = ejecutarOpciones(opcion, consola, productos);
                }catch(Exception e){
                    System.out.println("Ocurrió un error "+ e.getMessage());
                }
                finally{
                    System.out.println();
                }
            }
        }


        private static int mostrarMenu(Scanner consola){
            System.out.println("""
                Menu:
                1. Comprar Snack
                2. Mostrar ticket
                
                4. Salir
                Elige una opción \s""");
                return Integer.parseInt(consola.nextLine());
        }
        private static boolean ejecutarOpciones(int opcion, Scanner consola, List<Snack>productos){
            var salir = false;
            switch(opcion){
                case 1 -> comprarSnack(consola, productos);
                
                case 2 -> mostrarTicket(productos);

                case 4 -> {System.out.println("Regresa pronto");
                salir = true;
                }
                }
                return salir;
            }
       
        private static void comprarSnack(Scanner consola, List<Snack>productos){
            System.out.print("Que Snack quieres comprar (id)?");
            int idSnack = Integer.parseInt(consola.nextLine());
            //Validamos que el snack exista. 
            var snackEncontrado = false;
            for (Snack snack : SnaksList.getSnaksList()){
                if(idSnack == snack.getIdSnack()){
                    productos.add(snack);
                    System.out.println("Genial, Snack agregado: "+ snack.getNombre());
                    snackEncontrado = true;
                    break;
                }
            }
            if(!snackEncontrado){
                System.out.println("Id de snack no encontrado");
            }
        }

        private static void mostrarTicket(List<Snack> productos){
            var ticket = "*** Ticket de Venta ***";
            var total = 0.0;
            for (var producto : productos){
                ticket += "\n\t-" + producto.getNombre() + " - " + producto.getPrecio()+"€";
                total += producto.getPrecio();
            }
            ticket += "\n\tTotal -> " + total+ "€";
            System.out.println(ticket);
        }
    





}
