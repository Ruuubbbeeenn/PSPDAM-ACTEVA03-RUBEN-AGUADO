import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class Cocinero extends Thread {
    private final List<Pedido> pedidos;
    private final Object lock;
    private final String nombreCocinero;
    private final String logPath;

    public Cocinero(String nombreCocinero, List<Pedido> pedidos, Object lock, String logPath) {
        this.nombreCocinero = nombreCocinero;
        this.pedidos = pedidos;
        this.lock = lock;
        this.logPath = logPath;
    }

    @Override
    public void run() {
        while (true) {
            Pedido pedido;
            synchronized (lock) {
                if (pedidos.isEmpty()) {
                    break;
                }
                // tomar el primer pedido
                pedido = pedidos.remove(0);
                // registrar en archivo
                try (FileWriter fw = new FileWriter(logPath, true);
                     PrintWriter pw = new PrintWriter(fw)) {
                    pw.println("[" + nombreCocinero + "] tomó " + pedido);
                } catch (IOException e) {
                    System.err.println("Error escribiendo log: " + e.getMessage());
                }
            }

            // simular preparación
            System.out.println(nombreCocinero + " está preparando " + pedido.getNombre() + " (ID " + pedido.getId() + ")");
            try {
                Thread.sleep(1000 + (int)(Math.random() * 2000));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            synchronized (lock) {
                try (FileWriter fw = new FileWriter(logPath, true);
                     PrintWriter pw = new PrintWriter(fw)) {
                    pw.println("[" + nombreCocinero + "] completó " + pedido);
                } catch (IOException e) {
                    System.err.println("Error escribiendo log: " + e.getMessage());
                }
            }

            System.out.println(nombreCocinero + " completó " + pedido.getNombre() + " (ID " + pedido.getId() + ")");
        }
    }
}
