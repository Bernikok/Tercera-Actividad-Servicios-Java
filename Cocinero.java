package global;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Cocinero extends Thread {
    private List<Pedido> pedidos;
    private final Object lock;

    public Cocinero(String nombre, List<Pedido> pedidos, Object lock) {
        super(nombre);
        this.pedidos = pedidos;
        this.lock = lock;
    }

    @Override
    public void run() {
        while (true) {
            Pedido pedidoActual = null;

            synchronized (lock) {
                if (!pedidos.isEmpty()) {
                    pedidoActual = pedidos.remove(0);
                } else {
                    break; // No hay más pedidos
                }
            }

            if (pedidoActual != null) {
                prepararPedido(pedidoActual);
            }
        }
    }

    private void prepararPedido(Pedido pedido) {
        try {
            System.out.println(getName() + " está preparando " + pedido);
            Thread.sleep((int) (Math.random() * 2000) + 1000); // Simula tiempo de preparación

            synchronized (lock) {
                try (BufferedWriter writer = new BufferedWriter(new FileWriter("log_pedidos.txt", true))) {
                    writer.write(getName() + " preparó " + pedido + "\n");
                }
            }

            System.out.println(getName() + " terminó " + pedido);
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
        }
    }
}

