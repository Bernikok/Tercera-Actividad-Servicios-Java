package global;

import java.util.ArrayList;
import java.util.List;

public class Cocina {
    public static void main(String[] args) {
        Object lock = new Object();

        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(new Pedido(1, "Paella"));
        pedidos.add(new Pedido(2, "Pizza Margarita"));
        pedidos.add(new Pedido(3, "Hamburguesa"));
        pedidos.add(new Pedido(4, "Sushi"));
        pedidos.add(new Pedido(5, "Tacos"));
        pedidos.add(new Pedido(6, "Ensalada César"));

        Cocinero c1 = new Cocinero("Cocinero 1", pedidos, lock);
        Cocinero c2 = new Cocinero("Cocinero 2", pedidos, lock);
        Cocinero c3 = new Cocinero("Cocinero 3", pedidos, lock);

        c1.start();
        c2.start();
        c3.start();

        try {
            c1.join();
            c2.join();
            c3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Todos los pedidos han sido procesados.");
    }
}

