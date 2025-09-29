import controlador.ControladorBatalla;
import modelo.Combatiente;
import modelo.Jugador;
import modelo.Enemigo;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ControladorBatalla controller = new ControladorBatalla();
        String mensajeAccion = "";

        System.out.println("Reino de Kafka");

        System.out.println("\n-------------------------------------------");
        System.out.println("¡Bienvenido, " + controller.getJugador().getNombre() + "!");
        System.out.print("Escribe la frase épica que dirás al iniciar la batalla: ");

        String fraseUsuario = scanner.nextLine(); 
 
        controller.getJugador().setMensajeInicioBatalla(fraseUsuario);

        System.out.println("\n" + controller.getJugador().getMensajeInicioBatalla());
        System.out.println("-------------------------------------------\n");
        
        
        while (!controller.batallaTerminada()) {

            System.out.println("\n--------------------------------------");
            if (!mensajeAccion.isEmpty()) {
                System.out.println("Mensaje: " + mensajeAccion);
            }
            System.out.println(controller.getEstadoBatalla());
            
            Combatiente combatiente = controller.proximoTurno();
            
            if (combatiente == null) break;

            if (combatiente instanceof Jugador) {
                System.out.println("\n** Es tu turno, " + combatiente.getNombre() + " **");
                System.out.println("Elige una acción:");
                System.out.println(" [1] Atacar (Daño: " + combatiente.getAtaque() + ")");
                System.out.println(" [2] Habilidad Especial (Curación)");
                
                int opcion = -1;
                while (opcion < 1 || opcion > 2) {
                    System.out.print("Opción: ");
                    if (scanner.hasNextInt()) {
                        opcion = scanner.nextInt();
                        scanner.nextLine();
                    } else {
                        System.out.println("Entrada inválida. Intenta de nuevo.");
                        scanner.nextLine();
                    }
                }
                
                if (opcion == 1) {
                    System.out.print("Elige a que enemigo atacar.");
                    int indiceEnemigo = -1;
                    if (scanner.hasNextInt()) {
                        indiceEnemigo = scanner.nextInt();
                        scanner.nextLine();
                    } else {
                        scanner.nextLine();
                    }

                    mensajeAccion = controller.ataqueJugador(indiceEnemigo);
                    
                } else if (opcion == 2) {
                    mensajeAccion = controller.habilidadEspecialJugador();
                }

            } else if (combatiente instanceof Enemigo) {
                System.out.println("\n** Turno del Enemigo: " + combatiente.getNombre() + " **");

                mensajeAccion = controller.ejecutarTurnoEnemigo();

                try {
                    Thread.sleep(1500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        System.out.println(controller.getResultadoBatalla());
        
        scanner.close();
    }
}