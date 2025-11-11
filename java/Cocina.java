import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class Cocina {
    public static void main(String[] args) {
        String logPath = "log_pedidos.txt";
        // limpiar o crear log
        try (FileWriter fw = new FileWriter(logPath, false); PrintWriter pw = new PrintWriter(fw)) {
            pw.println("Inicio del registro de pedidos");
        } catch (IOException e) {
            System.err.println("No se pudo inicializar el log: " + e.getMessage());
        }

        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(new Pedido(1, "Paella"));
        pedidos.add(new Pedido(2, "Tortilla"));
        pedidos.add(new Pedido(3, "Gazpacho"));
        pedidos.add(new Pedido(4, "Croquetas"));
        pedidos.add(new Pedido(5, "Pulpo"));
        pedidos.add(new Pedido(6, "Fabada"));

        Object lock = new Object();

        int numCocineros = 3; // al menos 3
        List<Thread> hilos = new ArrayList<>();

        for (int i = 1; i <= numCocineros; i++) {
            Cocinero c = new Cocinero("Cocinero-" + i, pedidos, lock, logPath);
            hilos.add(c);
            c.start();
        }

        // esperar a que terminen
        for (Thread t : hilos) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Todos los pedidos han sido procesados.");
        try (FileWriter fw = new FileWriter(logPath, true); PrintWriter pw = new PrintWriter(fw)) {
            pw.println("Todos los pedidos han sido procesados.");
        } catch (IOException e) {
            System.err.println("Error escribiendo log final: " + e.getMessage());
        }
    }
}
